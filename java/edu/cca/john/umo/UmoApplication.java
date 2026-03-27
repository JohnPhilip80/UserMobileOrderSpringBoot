package edu.cca.john.umo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UmoApplication {

	public static void main(String[] args) {
		SpringApplication.run(UmoApplication.class, args);
		System.out.println("Welcome to User Mobile Order Application");
	}

}
