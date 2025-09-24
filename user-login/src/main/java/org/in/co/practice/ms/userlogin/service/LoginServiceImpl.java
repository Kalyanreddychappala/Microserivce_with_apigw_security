package org.in.co.practice.ms.userlogin.service;

import java.util.ArrayList;

import org.in.co.practice.ms.userlogin.dto.UserDto;
import org.in.co.practice.ms.userlogin.entity.UserEntity;
import org.in.co.practice.ms.userlogin.exception.DataNotExisted;
import org.in.co.practice.ms.userlogin.mapper.UserUtil;
import org.in.co.practice.ms.userlogin.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
@Service
public class LoginServiceImpl implements LoginService {
	@Autowired
	private UserRepository repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		UserEntity data=repo.findById(username).get();
		if(data==null) {
			throw new UsernameNotFoundException("No User Existed: "+username);
		}
		return new User(data.getEmail(), data.getPassword(), new ArrayList<>());
	}

	@Override
	public UserDto loadByUserEmail(String email) throws DataNotExisted {
		if(repo.findById(email).isEmpty()) {
			throw new DataNotExisted("No Data Existed: "+email);
		}
		return UserUtil.convertToDto(repo.findById(email).get());
	}

}
