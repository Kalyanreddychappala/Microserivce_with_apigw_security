package org.in.co.practice.ms.readallrecords.service;

import java.util.List;

import org.in.co.practice.ms.readallrecords.dto.UserDto;
import org.in.co.practice.ms.readallrecords.exception.DataNotExisted;

public interface UserService {
	
	public List<UserDto> getall()throws DataNotExisted;

}
