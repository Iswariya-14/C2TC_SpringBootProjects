package com.tnsif.springIOC;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringIocScopeApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringIocScopeApplication.class, args);
		System.out.println("Hello World");
	}

}