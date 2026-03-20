package com.webmvcservice.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/demowebmvc")
public class DemoWebMVCController {

	@Value("${server.port}")
	private String port;
	
    @GetMapping("/hello")
    public String hello() {
        return "Hello from Hello Service (Spring Boot 4.0.2)" + port;
    }
}


	


