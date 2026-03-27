package edu.cca.john.umo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MobileDto {
	private Long id;
	private String brand;
	private String model;
	private Integer yearLaunched;
	private Double price;
}
