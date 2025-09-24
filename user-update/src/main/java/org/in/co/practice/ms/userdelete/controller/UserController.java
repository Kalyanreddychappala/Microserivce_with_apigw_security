package org.in.co.practice.ms.userdelete.controller;

import org.in.co.practice.ms.userdelete.dto.UserDto;
import org.in.co.practice.ms.userdelete.exception.DataNotExisted;
import org.in.co.practice.ms.userdelete.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	@Autowired
	private UserService service;
	@PutMapping("/users/{email}")
	public ResponseEntity<UserDto> update(@PathVariable String email,@RequestBody UserDto dto) throws DataNotExisted{
		UserDto update=service.update(email, dto);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(update);
	}
}
