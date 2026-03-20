package com.webfluxservice.controller;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.webfluxservice.service.DemoWebFluxService;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/demowebflux")
public class DemoWebFluxController {
	
	@Autowired
	private DemoWebFluxService demoWebFluxService;
	
	@GetMapping("/hello")
	public String service() {
		return demoWebFluxService.getWelcome();
	
	}

    
	  @GetMapping("/datetime")
	    public Mono<String> getService() {
	        ZonedDateTime now = ZonedDateTime.now();
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
	                "EEEE, dd MMMM yyyy HH:mm:ss z"
	        );

	        return Mono.just("Webflux service - " + now.format(formatter));
	    }
	  
}