package org.in.co.practice.ms.userdelete.service;

import org.in.co.practice.ms.userdelete.dto.UserDto;
import org.in.co.practice.ms.userdelete.exception.DataNotExisted;

public interface UserService {
	
	public UserDto update(String email,UserDto dto)throws DataNotExisted;

}
