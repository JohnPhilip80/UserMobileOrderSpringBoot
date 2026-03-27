package edu.cca.john.umo.servicecontract;

import java.util.List;
import edu.cca.john.umo.dto.MobileDto;

public interface MobileService {
	MobileDto createMobile(MobileDto mobileDto);
	List<MobileDto> readAllMobiles();
	MobileDto readMobileById(Long id);
	MobileDto updateMobile(MobileDto mobileDto);
	String deleteMobile(Long id);
}
