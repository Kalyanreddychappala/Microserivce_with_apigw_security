package org.in.co.practice.ms.readsinglerecord.service;

import org.in.co.practice.ms.readsinglerecord.dto.UserDto;
import org.in.co.practice.ms.readsinglerecord.exception.DataNotExisted;

public interface UserService {
	
	public UserDto get(String email)throws DataNotExisted;

}
