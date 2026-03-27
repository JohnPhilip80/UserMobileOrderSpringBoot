package edu.cca.john.umo.mapper;

import edu.cca.john.umo.dto.AppUserDto;
import edu.cca.john.umo.model.AppUser;

public class AppUserMapper {
	public static AppUser mapToAppUser(AppUserDto appUserDto) {
		return new AppUser(appUserDto.getId(),appUserDto.getName(),appUserDto.getEmail(),appUserDto.getPassword(),appUserDto.getRoles());
	}
	public static AppUserDto mapToAppUserDto(AppUser appUser) {
		return new AppUserDto(appUser.getId(),appUser.getName(),appUser.getEmail(),appUser.getPassword(),appUser.getRoles());
	}
}
