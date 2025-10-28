package com.spring.boot.controller;

import java.security.Principal;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class UserOperationsController {
	
	@GetMapping("/home")
	public ResponseEntity<String> showHome(){
		return new ResponseEntity<String>("Hello, Welcome to home page!!",HttpStatus.OK);	
	}
	
	@GetMapping("/after")
	public ResponseEntity<String> afterLoginPage(){
		return new ResponseEntity<String>("Hello, Successfully logged in!!",HttpStatus.OK);	
	}
	
	@GetMapping("/user")
	public ResponseEntity<Authentication> showUserDetail(Principal principal){
		System.out.println("Logged in details ::"+principal.getName());
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		return new ResponseEntity<Authentication>(auth,HttpStatus.OK);	
	}
}
