package edu.cca.john.umo.dto;

import edu.cca.john.umo.model.ERole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppRoleDto {
	private Long id;
	private ERole name;
}
