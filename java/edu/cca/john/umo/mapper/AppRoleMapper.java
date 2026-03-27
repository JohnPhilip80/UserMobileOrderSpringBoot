package edu.cca.john.umo.mapper;

import edu.cca.john.umo.dto.AppRoleDto;
import edu.cca.john.umo.model.AppRole;

public class AppRoleMapper {
	public static AppRole mapToAppRole(AppRoleDto appRoleDto) {
		return new AppRole(appRoleDto.getId(),appRoleDto.getName());
	}
	public static AppRoleDto mapToAppRoleDto(AppRole appRole) {
		return new AppRoleDto(appRole.getId(),appRole.getName());
	}
}
