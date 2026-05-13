package com.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import springfox.documentation.swagger2.annotations.EnableSwagger2;

//import springfox.documentation.swagger2.annotations.EnableSwagger2;

@SpringBootApplication

@Swagger

public class BusReservationSystemPortalApplication {

	public static void main(String[] args) {
		SpringApplication.run(BusReservationSystemPortalApplication.class, args);
	}

}
