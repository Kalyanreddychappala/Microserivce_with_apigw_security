package in.co.practice.ms.user.registration.service;

import in.co.practice.ms.user.registration.dto.UserDto;
import in.co.practice.ms.user.registration.exception.DataAlreadyExisted;

public interface UserService {
	
	public UserDto create(UserDto dto)throws DataAlreadyExisted;

}
