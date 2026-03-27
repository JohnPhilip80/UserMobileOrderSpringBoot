package edu.cca.john.umo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.cca.john.umo.model.AppUser;

public interface AppUserRepository extends JpaRepository<AppUser,Long> {
	AppUser findByEmail(String email);
	boolean existsByEmail(String email);
}
