package org.in.co.practice.ms.userdelete.controller;

import org.in.co.practice.ms.userdelete.exception.DataNotExisted;
import org.in.co.practice.ms.userdelete.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	@Autowired
	private UserService service;
	@DeleteMapping("/users/{email}")
	public ResponseEntity<Object> delete(@PathVariable String email) throws DataNotExisted{
		service.delete(email);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("User delete Successfully");
	}
}
