package edu.cca.john.umo.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.cca.john.umo.dto.AppUserDto;
import edu.cca.john.umo.exception.AppUserAlreadyExistsException;
import edu.cca.john.umo.mapper.AppUserMapper;
import edu.cca.john.umo.repository.AppUserRepository;
import edu.cca.john.umo.servicecontract.AuthService;

@Service
public class AuthServiceImpl implements AuthService {
	@Autowired private AppUserRepository repo;
	@Override
	public AppUserDto registerUser(AppUserDto appUserDto) {
		if(repo.existsByEmail(appUserDto.getEmail()))
				throw new AppUserAlreadyExistsException(
						"User with email " + appUserDto.getEmail() + "already Exist!");
		return AppUserMapper.mapToAppUserDto(
				repo.save(
						AppUserMapper.mapToAppUser(
								appUserDto)));
	}

	@Override
	public String loginUser(AppUserDto appUserDto) {
		// TODO Auto-generated method stub
		return null;
	}

}
