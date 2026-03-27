package edu.cca.john.umo.mapper;

import edu.cca.john.umo.dto.MobileDto;
import edu.cca.john.umo.model.Mobile;

public class MobileMapper {
	public static Mobile mapToMobile(MobileDto mobileDto) {
		return new Mobile(mobileDto.getId(),mobileDto.getBrand(),mobileDto.getModel(),mobileDto.getYearLaunched(),mobileDto.getPrice());
	}
	public static MobileDto mapToMobileDto(Mobile mobile) {
		return new MobileDto(mobile.getId(),mobile.getBrand(),mobile.getModel(),mobile.getYearLaunched(),mobile.getPrice());
	}
}
