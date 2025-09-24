package org.in.co.practice.ms.readsinglerecord.serviceImpl;

import org.in.co.practice.ms.readsinglerecord.dto.UserDto;
import org.in.co.practice.ms.readsinglerecord.exception.DataNotExisted;
import org.in.co.practice.ms.readsinglerecord.mapper.UserUtil;
import org.in.co.practice.ms.readsinglerecord.repo.UserRepository;
import org.in.co.practice.ms.readsinglerecord.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepository repo;
	@Override
	public UserDto get(String email) throws DataNotExisted {
		if(repo.findById(email).isEmpty()) {
			throw new DataNotExisted("Data Not Existed: "+email);
		}
		return UserUtil.convertToDto(repo.findById(email).get());
	}

}
