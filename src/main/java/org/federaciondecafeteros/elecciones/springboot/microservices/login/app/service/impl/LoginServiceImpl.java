/**
 * 
 */
package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.impl;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.EleParamRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.LoginLogRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.MenuRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.UserRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dao.UserRoleRepository;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ChangePassword;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.CodeEvent;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.CredentialsDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ErrorLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.EventLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.LoginLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.RecoverPassword;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseGoogleDTO;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.ResponseLogDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.StartType;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.EleParam;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.LoginLog;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Menu;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Role;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.User;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.exception.RolesNotFoundInDB;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.mapper.MenuMapper;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.LoginResponse;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.response.ResponseOk;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.LoginService;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.client.LogClient;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.service.client.RecaptchaClient;
import org.federaciondecafeteros.elecciones.springboot.microservices.schema.adminuser.SoapResponseDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.schema.adminuser.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import javax.json.JsonPatch;
import javax.json.JsonStructure;
import javax.json.JsonValue;
import javax.servlet.http.HttpServletRequest;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

/**
 * @author Eperez
 *
 */

@Service
public class LoginServiceImpl implements LoginService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private UserRoleRepository userRoleRepository;

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private SecurityServiceImpl soapClientService;

	@Autowired
	private LogClient logClient;
	
	@Autowired
	private RecaptchaClient recaptchaClient;
	
	@Autowired
	private MenuRepository menuRepository;
	
	@Autowired
	private LoginLogRepository loginLogRepository;
	
	@Autowired
	private MenuMapper menuMapper;
	
	@Value("${jwt.secret}")
	private String secretKey;
	
	@Value("${jwt.time}")
	private Long time;
	
	@Value("${google.captcha}")
	private String secretCaptcha;

	private final HttpServletRequest request;

	public LoginServiceImpl(HttpServletRequest request) {
		this.request = request;
	}
	
	@Autowired
	private EleParamRepository eleParamRepository;

	@Override
	public List<String> ldapRoles(String application, String username, String password, User user, String validbloq) {

		List<String> listroles = new ArrayList<String>();
		UserDto userdto = null;

		SoapResponseDto soapresponsedto = soapClientService.userAuthentication(application, username, password);

		if (soapresponsedto.getState().equals("SUCCESS")) {
			if (soapresponsedto.getMessage().equals("Autenticacion exitosa")) {
				userdto = (UserDto) soapresponsedto.getResponse();
				listroles = userdto.getRolesList();
			} else {
				//actualiza los intentos de login fallidos
				if(validbloq.equalsIgnoreCase("S")) {
					EleParam param = eleParamRepository.findByTxLlave("NUMINTENTOS");
					Long varIntento = Long.parseLong(param.getTxValor());
					
					Long intentoBloq = (user.getNuIntentosLogin() + 1);
					user.setNuIntentosLogin(intentoBloq);
					if (intentoBloq >= varIntento)
						user.setDtBloqueoLogin(new Date());
					
					userRepository.saveAndFlush(user);
				}

				saveErrorLogDto(username, "Usuario no pasa validación LDAP. ", "{" + username + "," + application + "}", "/login");
				//throw new CredentialsNotFoundInLDAP(txMessage);
			}
		}
		return listroles;
	}

	@Override
	public String ldapRolesExistsInDataBase(List<String> roleslistldap, String dni) {

		String existRole = "";
		List<Role> roleListdb = userRoleRepository.findByRoles(dni);
		String roles = "Roles ";
		if (!roleListdb.isEmpty()) {
			for (String variable : roleslistldap) {
				// Se compara con el campo txName donde se almacena el nombre del rol en LDAP
				// if (roleListdb.get(0).getTxName().compareToIgnoreCase(variable) == 0) {
				if (roleListdb.get(0).getTxRole().compareToIgnoreCase(variable) == 0) {
					existRole = roleListdb.get(0).getTxRole();
					break;
				}
				roles = roles + ", " + variable;
			}
		} else {
			throw new RolesNotFoundInDB(roles + "no se enuentra resgistrado en la base de datos");
		}
		return existRole;
	}

	private LoginLogDto getLoginLogDto(String txDniUser, String txToken) {
		return LoginLogDto.builder().txCnUser(txDniUser)
				.dtBegin(new Date())
				.dtEnd(new Date(System.currentTimeMillis() + time))
				.nmLogoutReason(1)
				.txNameMachine(request.getLocalName())
				.txRealIp(request.getLocalAddr())
				.txRemoteIp(request.getRemoteAddr())
				.txSessionServer(txToken).build();
	}

	private EventLogDto toEventLogDto(Long cdUser, Integer codeEvent) {
		return EventLogDto.builder().cdUser(cdUser).cdEvent(codeEvent).build();
	}

	private void saveErrorLogDto(String txUserName, String message, String jsonIn, String portlet) {

		ErrorLogDto error = ErrorLogDto.builder().txCreationUser(txUserName).txDni(txUserName).txMessage(message)
				.txInJson(jsonIn).txPortlet(portlet).txLocalName(request.getLocalName())
				.txRemoteIp(request.getLocalAddr()).txRemoteIp(request.getRemoteAddr()).build();

		this.saveError(logClient, error);
	}

	public User getUserByUserName(String userName) {
		if (!userName.equalsIgnoreCase(""))
			return userRepository.findByTxDniUser(userName);
		return null;
	}
	
	
	private List<Menu> getMenuOption(String rol) {
		if (!rol.equalsIgnoreCase(""))
			return menuRepository.findByMenuOption(rol);
		return Collections.emptyList();
	}
	
	@Override
	public LoginResponse credentialsValidate(CredentialsDto credentials) {

		boolean response = validateRecaptcha(credentials);
		if(!response){
			return LoginResponse.builder().cdUser(0l).nuIdUser("").fullName("")
                    .startType(StartType.User_Block.getCode()).role("")
                    .message("Error al iniciar sesión.").build(); 
		}
		
		User user = getUserByUserName(credentials.username());
		if (user == null)
			return LoginResponse.builder().cdUser(0l).nuIdUser("").fullName("")
					.startType(StartType.User_Block.getCode()).role("")
					.message("Error al iniciar sesión.").build();
		
		//valida si ya paso el tiempo de espera del bloqueo del login
		if (user.getDtBloqueoLogin() != null) {
			Long timeBloq = userRepository.getTimeBloq(user.getTxDniUser());
			EleParam param = eleParamRepository.findByTxLlave("TIEMPOBLOQUEO");
			Long varTimeBloq = Long.parseLong(param.getTxValor());
			if (timeBloq < varTimeBloq) {
				saveErrorLogDto(credentials.username(), "Usuario bloqueado por intentos fallidos de Login.",
						"{" + credentials.username() + "," + credentials.application() + "}", "/login");
				return LoginResponse.builder().cdUser(0l).nuIdUser("").fullName("")
						.startType(StartType.User_Block.getCode()).role("")
						.message("Error al iniciar sesión.").build();
			} else {
				user.setNuIntentosLogin(0L);
				user.setDtBloqueoLogin(null);
				userRepository.saveAndFlush(user);
			}
		}		
			
		List<String> roleslist = ldapRoles(credentials.application(), credentials.username(), credentials.password(), user, "S");
		String varRole = null;
		String txMessage = "";
		/*
		 * for (String variable : roleslist) { System.out.println("Rol: "+variable); }
		 */

		if (roleslist.isEmpty()) {
			return LoginResponse.builder().cdUser(0l).nuIdUser("").fullName("")
					.startType(StartType.User_Block.getCode()).role(varRole)
					.message("Error al iniciar sesión.")
					.build();
		} else {
			String rolBd = ldapRolesExistsInDataBase(roleslist, credentials.username());
			// if (ldapRolesExistsInDataBase(roleslist, credentials.username())) {
			if (!rolBd.equalsIgnoreCase("")) {

				// User user = getUserByUserName(credentials.username());
				
				//Crea Token de Autorización
				//String token = "";
				String token = getJWTToken(user.getTxDniUser(), rolBd);
				
				if (user.getNuActive() == 1) {
					
					LoginResponse login = new LoginResponse();
					login.setRole(rolBd);
					login.setToken(token);
					
					List<Menu> listMenu = getMenuOption(rolBd);
					
					
					ResponseLogDto responseLogDto = this.saveLogin(logClient, getLoginLogDto(user.getCdUser().toString(), token));

					if(!responseLogDto.status().equalsIgnoreCase("200"))
						return LoginResponse.builder().cdUser(0l)
								.nuIdUser("")
								.fullName("")
								.startType(StartType.User_Block.getCode())
								//.role(varRole)
								.message("Error al iniciar sesión.")
								.build();
					
					if (user.getNuResetPassword() == 1) {
						//RESPUESTA CUANDO DEBE CAMBIAR LA CONTRASEÑA
						return LoginResponse.builder()
									.nuIdUser(user.getTxDniUser().toString())
									.fullName(user.getTxFirstName() + " " + user.getTxLastName())
									.startType(StartType.User_ChangePass.getCode())
									.message("Las credenciales han sido validadas satisfactoriamente.")
								.build();

					} else {
						//RESPUESTA DE CREDENCIALES ACEPTADAS
						user.setNuIntentosLogin(0L);
						user.setDtBloqueoLogin(null);
						userRepository.saveAndFlush(user);
						
						return LoginResponse.builder()
									.cdUser(user.getCdUser().longValue())
									.nuIdUser(user.getTxDniUser().toString())
									.fullName(user.getTxFirstName() + " " + user.getTxLastName())
									.startType(StartType.User_Ok.getCode())
									.role(rolBd.toString())
									.token(token)
									.listMenuDto(menuMapper.toListMenuDto(listMenu))
									//.email(user.getTxEmail().toString()).role(rolBd)
									.message("Las credenciales han sido validadas satisfactoriamente.")
								.build();
					}
				} else {
					return LoginResponse.builder().cdUser(0l).nuIdUser(user.getCdUser().toString()).fullName("")
							.startType(StartType.User_Block.getCode()).role("")
							.message("Error al iniciar sesión.").build();
				}
			} else {
				txMessage = "Error al iniciar sesión.";
				saveErrorLogDto(credentials.username(), txMessage + " - no pasa validacion base de datos.",
						"{" + credentials.username() + "," + credentials.application() + "}", "/login");
				return LoginResponse.builder().cdUser(0l).nuIdUser(credentials.username()).fullName("")
						.startType(StartType.User_Block.getCode()).role(varRole).message(txMessage).build();
			}
		}
	}

	@Override
	public LoginResponse recoverPassword(RecoverPassword passwordrecovery) {

		if (passwordrecovery.application() != null && passwordrecovery.username() != null) {

			User user = userRepository.findByTxDniUser(passwordrecovery.username());
			
			if (user != null) {
				
				if(user.getTxEmail() == null || user.getTxEmail().equalsIgnoreCase(""))
					return LoginResponse.builder().cdUser(0l).nuIdUser("").fullName("")
							.startType(StartType.User_Block.getCode())
							.message("Usuario no tiene un correo electrónico asignado, no es posible recuperar la contraseña.")
							.build();
				
				SoapResponseDto soapresponsedto = soapClientService.userPassswordRecoveryV2(
						passwordrecovery.application(), passwordrecovery.username(), user.getTxEmail());

				if (soapresponsedto.getState().equals("SUCCESS")) {

					user.setNuResetPassword(1L);
					userRepository.saveAndFlush(user);
					this.saveEvent(logClient, toEventLogDto(user.getCdUser(), CodeEvent.Recovery_Pwd.getCode()));
					
					return LoginResponse.builder().cdUser(user.getCdUser().longValue())
							.nuIdUser(user.getCdUser().toString())
							.fullName(user.getTxFirstName() + " " + user.getTxLastName())
							.startType(StartType.User_Ok.getCode())
							.message(
									"El proceso de recuperar contraseña fue ejecutado satisfactoriamente, usuario y clave temporales fueron enviados al correo electrónico "
											+ user.getTxEmail() + " .")
							.build();
				} else {

					saveErrorLogDto(passwordrecovery.username(),
							"Ocurrio un error al consumir el LDAP, el mensaje devuelto por el servicio es: "
									+ soapresponsedto.getMessage(),
							"{" + passwordrecovery.username() + "," + passwordrecovery.application() + "}", "/login");

					return LoginResponse.builder().cdUser(0l).nuIdUser("").fullName("")
							.startType(StartType.User_Block.getCode())
							.message("Ocurrio un error al consumir el LDAP, el mensaje devuelto por el servicio es: "
									+ soapresponsedto.getMessage())
							.build();
				}
			} else {
				return LoginResponse.builder().cdUser(0l).nuIdUser("").fullName("")
						.startType(StartType.User_Block.getCode())
						.message("Ocurrio un error, el usuario no esta habilitado para la aplicación "
								+ passwordrecovery.application() + " no es posible intentar recuperar la contraseña.")
						.build();
			}
		} else {
			return LoginResponse.builder().cdUser(0l).nuIdUser("").fullName("")
					.startType(StartType.User_Block.getCode())
					.message("Olvido un enviar un parametro, los valores enviados son: para la aplicación es "
							+ passwordrecovery.application() + " y para el usuario es " + passwordrecovery.username())
					.build();
		}
	}

	@Override
	public LoginResponse changePassword(ChangePassword changepassword) {

		String txMessage = "";
		String txMessage1 = "";
		User user = userRepository.findByTxDniUser(changepassword.username());
		if (user != null) {
			if (changepassword.application() != null && changepassword.username() != null
					&& changepassword.password() != null && changepassword.newpassword() != null) {

				if (changepassword.password().equals(changepassword.newpassword()))
					return LoginResponse.builder().cdUser(0l).nuIdUser("").fullName("")
							.startType(StartType.User_Block.getCode()).message("Contraseña no puede ser igual a la anterior").build();
					
			    String pattern = "(?=.*[0-9])(?=.*[a-z])(?=.*[@#$%^&+=.*_-])(?=\\S+$).{8,}";
			    if (!changepassword.newpassword().matches(pattern))
			    	return LoginResponse.builder().cdUser(0l).nuIdUser("").fullName("")
							.startType(StartType.User_Block.getCode()).message("Contraseña no cumple estandar").build();
				
				SoapResponseDto soapresponsedto = soapClientService.userChangePassword(changepassword.application(),
						changepassword.username(), changepassword.password(), changepassword.newpassword());

				// if (soapresponsedto.getState().equals("SUCCESS")) {
				if (soapresponsedto.getResponse().equals("Cambio de clave exitoso")) {
					user.setNuResetPassword(0L);
					userRepository.saveAndFlush(user);
					this.saveEvent(logClient, toEventLogDto(user.getCdUser(), CodeEvent.Change_Pwd.getCode()));
					
					List<String> roleslist = ldapRoles(changepassword.application(), changepassword.username(), changepassword.newpassword(), user, "N");
					
					String rolBd = ldapRolesExistsInDataBase(roleslist, changepassword.username());
					List<Menu> listMenu = getMenuOption(rolBd);
					
					//Crea Token de Autorización
					String token = getJWTToken(user.getTxDniUser(), rolBd);
					
					ResponseLogDto responseLogDto = this.saveLogin(logClient, getLoginLogDto(user.getCdUser().toString(), token));

					if(!responseLogDto.status().equalsIgnoreCase("200"))
						return LoginResponse.builder().cdUser(0l)
								.nuIdUser("")
								.fullName("")
								.startType(StartType.User_Block.getCode())
								.message("Error cambiando la contraseña.")
								.build();
					
					return LoginResponse
							.builder()
								.cdUser(user.getCdUser().longValue())
								.nuIdUser(user.getTxDniUser().toString())
								.fullName(user.getTxFirstName() + " " + user.getTxLastName())
								.startType(StartType.User_Ok.getCode())
								.role(rolBd.toString())
								.listMenuDto(menuMapper.toListMenuDto(listMenu))
								//.email(user.getTxEmail().toString()).role(rolBd)
								.token(token)
								.message("El proceso de cambiar contraseña fue ejecutado satisfactoriamente.")
							.build();
				} else {

					txMessage = "Ocurrio un error al consumir el LDAP, el mensaje devuelto por el servicio es: "+ soapresponsedto.getMessage();
					txMessage1 = "No se pudo cambiar la contraseña.";
							
					saveErrorLogDto(changepassword.username(), txMessage,
							"{" + changepassword.username() + "," + changepassword.application() + "}",
							"/chagepassword");

					return LoginResponse.builder().cdUser(0l).nuIdUser("").fullName("")
							.startType(StartType.User_Block.getCode()).message(txMessage1).build();
				}
			} else {
				return LoginResponse.builder().cdUser(0l).nuIdUser("").fullName("")
						.startType(StartType.User_Block.getCode())
						.message("Olvido un enviar un parametro, los valores enviados son: para la aplicación es "
								+ changepassword.application() + " y para el usuario es " + changepassword.username())
						.build();
			}
		} else {
			return LoginResponse.builder().cdUser(0l).nuIdUser("").fullName("")
					.startType(StartType.User_Block.getCode())
					.message("Usuario " + changepassword.username() + " no esta habilitado para la aplicación "
							+ changepassword.application() + ", no es posible actualizar la contraseña.")
					.build();
		}
	}

	@Override
	public CredentialsDto patchLogin(JsonPatch patch) {
		CredentialsDto structCredentiasl = new CredentialsDto();
		JsonStructure target = objectMapper.convertValue(structCredentiasl, JsonStructure.class);
		JsonValue patchedUser = patch.apply(target);
		return objectMapper.convertValue(patchedUser, CredentialsDto.class);
	}
	
	
	private String getJWTToken(String username, String role) {
		//String secretKey = "mySecretKey";
		//System.out.println(secretKey);
		List<GrantedAuthority> grantedAuthorities = AuthorityUtils
				.commaSeparatedStringToAuthorityList(role);
		
		String token = Jwts
				.builder()
				.setId("eleccionesJWT")
				.setSubject(username)
				.claim("authorities",
						grantedAuthorities.stream()
								.map(GrantedAuthority::getAuthority)
								.collect(Collectors.toList()))
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis() + time))
				.signWith(SignatureAlgorithm.HS512,
						secretKey.getBytes()).compact();

		return "Bearer " + token;
	}
	
	private boolean  validateRecaptcha(CredentialsDto credentials) {
		boolean response = false;
		try {	
			ResponseGoogleDTO responseGoogle = recaptchaClient.getValidationCaptcha(secretCaptcha,credentials.recaptcha());
									
			if(responseGoogle.success().equals("false")) {
				response  = false;
			}else if(responseGoogle.success().equals("true")){
				response  = true;
			}
			return response;
		}catch (Exception e) {
			return false;
		}

	}	
	
	public ResponseOk validateToken(String txToken) {
		
		try {
			
			LoginLog loginLog = loginLogRepository.findByTxSessionServer(txToken);
			if(loginLog != null) {
				
				if(loginLog.getNmLogoutReason() == 1)
					return ResponseOk.builder().codResponse(1)
						.message("Token validado.")
						.status("200").build();
				
				loginLog.setNmLogoutReason(2);
				loginLogRepository.saveAndFlush(loginLog);
				
			}
		
			return ResponseOk.builder().codResponse(2)
					.message("Token invalidado.")
					.status("400").build();
		} catch(Exception e) {
			return ResponseOk.builder().codResponse(2)
				.message("Token invalidado.")
				.status("400").build();
		}
	}

	@Override
	public ResponseOk cierreSesion(CredentialsDto credentials) {
		try {
			
			User user = getUserByUserName(credentials.username());
			if (user == null)
				return ResponseOk.builder().codResponse(2)
						.message("No se pudo cerrar la sesión.")
						.status("400").build();
			
			loginLogRepository.updateLoginLogout(user.getCdUser().toString());
		
			return ResponseOk.builder().codResponse(1)
					.message("Cierre de sesión correctamente.")
					.status("200").build();
			
		} catch(Exception e) {
			return ResponseOk.builder().codResponse(2)
				.message("Error, cierre de sesión.")
				.status("400").build();
		}
	}
	

}
