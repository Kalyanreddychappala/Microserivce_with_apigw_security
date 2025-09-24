package org.in.co.practice.ms.userlogin.controller;

import java.util.HashMap;
import java.util.Map;

import org.in.co.practice.ms.userlogin.dto.UserDto;
import org.in.co.practice.ms.userlogin.securityConfig.JwtUtils;
import org.in.co.practice.ms.userlogin.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {
	@Autowired
	private LoginService service;
	@Autowired
	private AuthenticationManager manager;
	@Autowired
	private JwtUtils jwtUtils;
	
	@PostMapping("/login")
	public ResponseEntity<Object> login(@RequestBody UserDto dto){
		if(dto==null||dto.getEmail().length()<6||dto.getPassword()==null||dto.getPassword().length()<6) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid Details");
		}
		
		Authentication auth=manager.authenticate(new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword()));
		if(auth.isAuthenticated()) {
			UserDetails user=service.loadUserByUsername(dto.getEmail());
			String token=jwtUtils.generateToken(user);
			Map<String, String> response=new HashMap<>();
			response.put("access_token", token);
			return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
		}
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("LoginFail");
	}
	
}

