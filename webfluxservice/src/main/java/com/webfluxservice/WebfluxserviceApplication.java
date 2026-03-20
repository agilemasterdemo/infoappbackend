package com.webfluxservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient  // need for eureka discovery client
public class WebfluxserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(WebfluxserviceApplication.class, args);
	}

}
