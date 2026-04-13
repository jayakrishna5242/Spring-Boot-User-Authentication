package com.vcube.authentication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.authentication.model.Rider;
import com.vcube.authentication.service.RiderService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api")
public class RiderController {

	@Autowired
	public RiderService service;

	@GetMapping("/get")
	public String getAccess(HttpServletRequest req) {
		return service.getAccess()+" Your Session Id is -> " + req.getSession().getId();
	}
	
	@PostMapping("/login")
	public Rider login(@RequestBody Rider r) {
		return service.login(r);
	}
	
	
	@PostMapping("/register")
	public Rider register(@RequestBody Rider r) {
		return service.register(r);
	}

}
