package edu.cca.john.umo.dto;

import edu.cca.john.umo.model.AppUser;
import edu.cca.john.umo.model.Mobile;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDto {
	private Long id;
	private AppUser appUser;
	private Mobile mobile;
}
