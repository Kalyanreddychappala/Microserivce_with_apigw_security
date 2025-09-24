package org.in.co.practice.ms.readallrecords.controller;

import java.util.List;

import org.in.co.practice.ms.readallrecords.dto.UserDto;
import org.in.co.practice.ms.readallrecords.exception.DataNotExisted;
import org.in.co.practice.ms.readallrecords.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	@Autowired
	private UserService service;
	@GetMapping("/allusers")
	public ResponseEntity<List<UserDto>> getAll() throws DataNotExisted{
		List<UserDto> response=service.getall();
		return ResponseEntity.status(HttpStatus.OK).body(response);
	}
}
