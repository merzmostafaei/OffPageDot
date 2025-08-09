package com.EndPointController.OffPageDot;

import org.springframework.boot.SpringApplication;

public class TestOffPageDotApplication {

	public static void main(String[] args) {
		SpringApplication.from(OffPageDotApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
