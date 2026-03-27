package edu.cca.john.umo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.cca.john.umo.dto.MobileDto;
import edu.cca.john.umo.servicecontract.MobileService;

@RestController
@RequestMapping("/api/mobiles")
public class MobileController {
	@Autowired private MobileService service;
	
	@PostMapping public ResponseEntity<MobileDto> createMobile(
			@RequestBody MobileDto mobileDto){
		return new ResponseEntity<MobileDto>(
				service.createMobile(mobileDto),HttpStatus.CREATED);
	}
	
	@GetMapping public ResponseEntity<MobileDto> readMobileById(@PathVariable Long mobileId){
		return new ResponseEntity<MobileDto>(
				service.readMobileById(mobileId),HttpStatus.OK);
	}
	
	@GetMapping public ResponseEntity<List<MobileDto>> readAllMobiles(){
		return new ResponseEntity<List<MobileDto>>(service.readAllMobiles(),HttpStatus.OK);
	}
	
	@PutMapping public ResponseEntity<MobileDto> updateMobile(@RequestBody MobileDto mobileDto){
		return new ResponseEntity<MobileDto>(service.updateMobile(mobileDto),HttpStatus.OK);
	}
	
	@DeleteMapping public ResponseEntity<String> deleteMobile(@PathVariable Long mobileId){
		return new ResponseEntity<String>(service.deleteMobile(mobileId),HttpStatus.OK);
	}
}
