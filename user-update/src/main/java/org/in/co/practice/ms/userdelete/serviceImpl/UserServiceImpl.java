package org.in.co.practice.ms.userdelete.serviceImpl;

import org.in.co.practice.ms.userdelete.dto.UserDto;
import org.in.co.practice.ms.userdelete.exception.DataNotExisted;
import org.in.co.practice.ms.userdelete.mapper.UserUtil;
import org.in.co.practice.ms.userdelete.repository.UserRepository;
import org.in.co.practice.ms.userdelete.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepository repo;

	@Override
	public UserDto update(String email, UserDto dto) throws DataNotExisted {
		if(repo.findById(email).isEmpty()) {
			throw new DataNotExisted("No Data Existed in the given mail id: "+email);
		}
		
		return UserUtil.convertToDto(repo.save(UserUtil.convertToEntity(dto)));
	}

}
