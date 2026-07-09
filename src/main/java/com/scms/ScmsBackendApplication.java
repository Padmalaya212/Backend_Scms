package com.scms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;



@SpringBootApplication
public class ScmsBackendApplication {

	public static void main(String[] args) {
		System.out.println(" Server starting....");
		
		SpringApplication.run(ScmsBackendApplication.class, args);
	}

}
