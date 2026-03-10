package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity;

import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Jsalina529
 *
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table (name = "ELE_LOGIN_LOG")
@NamedQuery (name = "LoginLog.findAll", query = "SELECT e FROM LoginLog e")
public class LoginLog {

	@Id
	@Column(name = "ID_ELE_LOGIN_LOG", unique = true, nullable = false)
	@GeneratedValue(generator = "SeqcdLoginLog")
	@SequenceGenerator(name = "SeqcdLoginLog", sequenceName = "ELE_LOGIN_LOG_SEQ", allocationSize = 1)
	private Long cdLoginLog;
	
	@Size(max = 100)
	@Column(name = "SESSION_ID")
	private String  txSessionId;
	
	@Size(max = 20)
	@Column(name = "CN_USER", nullable = false)
	private String  txCnUser;
	
	@Column(name = "DT_BEGIN", nullable = false)
	@Temporal(TemporalType.DATE)
	private Date dtBegin;
	
	@Column(name = "DT_END")
	@Temporal(TemporalType.DATE)
	private Date dtEnd;
	
	@Size(max = 20)
	@Column(name = "REMOTE_IP", nullable = false)
	private String txRemoteIp;
	
	@Size(max = 20)
	@Column(name = "REAL_IP", nullable = false)
	private String txRealIp;
	
	@Column(name = "LOGOUT_REASON", nullable = false)
	private Integer nmLogoutReason;
	
	@Size(max = 100)
	@Column(name = "NAME_MACHINE")
	private String txNameMachine;
	
	@Size(max = 500)
	@Column(name = "SESSION_SERVER")
	private String txSessionServer;
	
}
