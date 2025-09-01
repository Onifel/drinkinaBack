package com.drinkina;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.drinkina"})
public class DrinkinaApplication {
	public static void main(String[] args) {
		SpringApplication.run(DrinkinaApplication.class, args);
	}
}
