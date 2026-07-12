package com.duoc.reservams.eurekaserver;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class ReservamsEurekaServerApplicationTests {

	@Value("${spring.application.name}")
	private String applicationName;

	@Value("${server.port}")
	private int serverPort;

	@Value("${eureka.client.register-with-eureka}")
	private boolean registerWithEureka;

	@Value("${eureka.client.fetch-registry}")
	private boolean fetchRegistry;

	@Test
	void contextLoads() {
		assertNotNull(applicationName);
	}

	@Test
	void shouldLoadEurekaServerConfiguration() {
		assertEquals("reservams-eureka-server", applicationName);
		assertEquals(8761, serverPort);
		assertFalse(registerWithEureka);
		assertFalse(fetchRegistry);
	}

	@Test
	void shouldHaveSpringBootApplicationAnnotation() {
		boolean hasAnnotation = ReservamsEurekaServerApplication.class
				.isAnnotationPresent(SpringBootApplication.class);

		assertTrue(hasAnnotation);
	}

	@Test
	void shouldHaveEnableEurekaServerAnnotation() {
		boolean hasAnnotation = ReservamsEurekaServerApplication.class
				.isAnnotationPresent(EnableEurekaServer.class);

		assertTrue(hasAnnotation);
	}

	@Test
	void shouldCreateApplicationInstance() {
		ReservamsEurekaServerApplication application =
				new ReservamsEurekaServerApplication();

		assertNotNull(application);
	}
}