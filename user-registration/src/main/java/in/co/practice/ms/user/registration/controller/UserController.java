package in.co.practice.ms.user.registration.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.co.practice.ms.user.registration.dto.UserDto;
import in.co.practice.ms.user.registration.exception.DataAlreadyExisted;
import in.co.practice.ms.user.registration.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	private UserService service;
	@PostMapping("/users")
	public ResponseEntity<UserDto> create(@RequestBody UserDto dto) throws DataAlreadyExisted{
		UserDto add=service.create(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(add);
	}
}
