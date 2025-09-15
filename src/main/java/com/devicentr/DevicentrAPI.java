package com.devicentr;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableAutoConfiguration
public class DevicentrAPI {

	public static void main(String[] args) {
		SpringApplication.run(DevicentrAPI.class, args);
	}

}
