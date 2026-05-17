package com.duoc.reservams.eurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

// Marca esta aplicación como servidor Eureka
@EnableEurekaServer
@SpringBootApplication
public class ReservamsEurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReservamsEurekaServerApplication.class, args);
	}
}