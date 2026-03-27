package edu.cca.john.umo.serviceimpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.cca.john.umo.dto.MobileDto;
import edu.cca.john.umo.exception.MobileNotFoundException;
import edu.cca.john.umo.mapper.MobileMapper;
import edu.cca.john.umo.model.Mobile;
import edu.cca.john.umo.repository.MobileRepository;
import edu.cca.john.umo.servicecontract.MobileService;
@Service
public class MobileServiceImpl implements MobileService {
	@Autowired private MobileRepository repo;
	@Override
	public MobileDto createMobile(MobileDto mobileDto) {
		return MobileMapper.mapToMobileDto(
				repo.save(
						MobileMapper.mapToMobile(
								mobileDto)));
	}

	@Override
	public List<MobileDto> readAllMobiles() {
		return repo.findAll()
				.stream()
				.map(MobileMapper::mapToMobileDto)
				.collect(Collectors.toList());
		
	}

	@Override
	public MobileDto readMobileById(Long id) {
		Mobile mobile = repo
				.findById(id)
				.orElseThrow(()-> new MobileNotFoundException(
						"Mobile Not Found with Id " + id + "!"));
		return MobileMapper.mapToMobileDto(
				mobile);
	}

	@Override
	public MobileDto updateMobile(MobileDto mobileDto) {
		repo.findById(mobileDto.getId())
				.orElseThrow(()-> new MobileNotFoundException(
						"Mobile Not Found with Id " + mobileDto.getId() + "!"));
		return MobileMapper.mapToMobileDto(
				repo.save(
						MobileMapper.mapToMobile(
								mobileDto)));
	}

	@Override
	public String deleteMobile(Long id) {
		repo.delete(
				repo.findById(id)
				.orElseThrow(()-> new MobileNotFoundException(
						"Mobile Not Found with Id " + id + "!"))
				);
		return "Mobile Deleted Successfully!";
		
	}

}
