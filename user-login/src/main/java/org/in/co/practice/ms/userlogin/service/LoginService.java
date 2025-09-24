package org.in.co.practice.ms.userlogin.service;

import org.in.co.practice.ms.userlogin.dto.UserDto;
import org.in.co.practice.ms.userlogin.exception.DataNotExisted;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface LoginService extends UserDetailsService {
	
	public UserDto loadByUserEmail(String email)throws DataNotExisted;

}
