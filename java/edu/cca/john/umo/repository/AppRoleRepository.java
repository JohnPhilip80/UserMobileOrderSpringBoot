package edu.cca.john.umo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.cca.john.umo.model.AppRole;
import edu.cca.john.umo.model.ERole;

public interface AppRoleRepository extends JpaRepository<AppRole,Long> {
	AppRole getAppRoleByName(ERole roleName);
}
