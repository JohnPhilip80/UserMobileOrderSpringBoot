package edu.cca.john.umo.dto;

import java.util.HashSet;
import java.util.Set;
import edu.cca.john.umo.model.AppRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppUserDto {
	private Long id;
	private String name;
	private String email;
	private String password;
	private Set<AppRole> roles = new HashSet<AppRole>();
}
