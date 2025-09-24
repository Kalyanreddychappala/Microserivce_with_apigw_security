package org.in.co.practice.ms.readsinglerecord.controller;

import org.in.co.practice.ms.readsinglerecord.dto.UserDto;
import org.in.co.practice.ms.readsinglerecord.exception.DataNotExisted;
import org.in.co.practice.ms.readsinglerecord.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	@Autowired
	private UserService service;
	@GetMapping("/users/{email}")
	public ResponseEntity<UserDto> get(@PathVariable String email) throws DataNotExisted{
		UserDto response=service.get(email);
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
}
