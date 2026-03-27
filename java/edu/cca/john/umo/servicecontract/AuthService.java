package edu.cca.john.umo.servicecontract;

import edu.cca.john.umo.dto.AppUserDto;

public interface AuthService {
	AppUserDto registerUser(AppUserDto appUserDto);
	String loginUser(AppUserDto appUserDto);
}
