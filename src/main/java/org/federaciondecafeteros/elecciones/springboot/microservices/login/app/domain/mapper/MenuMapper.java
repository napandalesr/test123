package org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.mapper;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.MenuDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.dto.SubMenuDto;
import org.federaciondecafeteros.elecciones.springboot.microservices.login.app.domain.entity.Menu;
import org.springframework.stereotype.Component;



@Component
public class MenuMapper {

	public List<MenuDto> toListMenuDto(List<Menu> listMenu) {
		
		if(listMenu != null && !listMenu.isEmpty()) {
			return toMenuDto(listMenu);
		}
		return Collections.emptyList();

	}

	private List<MenuDto> toMenuDto(List<Menu> listMenu) {
		
		
		List<MenuDto> listMenuDTO = new ArrayList<>();
		List<SubMenuDto> listSubMenuDTO = new ArrayList<>();
		
		MenuDto menuDto = new MenuDto();;
		SubMenuDto subMenuDto = new SubMenuDto();;
		
		
		Integer i  = 0;
		Integer j  = 0;
		Integer Sw = 0;
		
		for( Menu menu:listMenu) {
			
			if ("M".equals(menu.getTxType())) {

				if (Sw>0) {

					menuDto.subMenu(listSubMenuDTO);
					listMenuDTO.add(i, menuDto);
					i = i + 1;
				
				}
				
				Sw = 1;
				j = 0;
				
				menuDto = new MenuDto();
				listSubMenuDTO = new ArrayList<>();

				menuDto.txLabel(menu.getTxDescription());
				menuDto.txIcon(menu.getTxIcon());
				menuDto.txUrl(menu.getTxto());
					
				
				
			}
			else {
				
				subMenuDto = new SubMenuDto();	
				subMenuDto.txLabel(menu.getTxDescription());
				subMenuDto.txIcon(menu.getTxIcon());
				subMenuDto.txUrl(menu.getTxto());
				
				
				listSubMenuDTO.add(j, subMenuDto);
				j = j+1;
			}
			
			
			
		}
		

		menuDto.subMenu(listSubMenuDTO);
		listMenuDTO.add(i, menuDto);
		
		return listMenuDTO;
	}
	
	
	
	

	
	
	
	
}
