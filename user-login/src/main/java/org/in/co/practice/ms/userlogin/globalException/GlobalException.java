package org.in.co.practice.ms.userlogin.globalException;

import java.util.HashMap;
import java.util.Map;

import org.in.co.practice.ms.userlogin.exception.DataNotExisted;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalException {
	@ExceptionHandler(exception = {DataNotExisted.class,UsernameNotFoundException.class})
	public ResponseEntity<Object> getException(Exception e){
		Map<String, String> error=new HashMap<>();
		error.put("Message", e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
	
}
