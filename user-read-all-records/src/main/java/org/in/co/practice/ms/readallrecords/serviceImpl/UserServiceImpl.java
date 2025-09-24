package org.in.co.practice.ms.readallrecords.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.in.co.practice.ms.readallrecords.dto.UserDto;
import org.in.co.practice.ms.readallrecords.entity.UserEntity;
import org.in.co.practice.ms.readallrecords.exception.DataNotExisted;
import org.in.co.practice.ms.readallrecords.mapper.UserUtil;
import org.in.co.practice.ms.readallrecords.repo.UserRepository;
import org.in.co.practice.ms.readallrecords.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepository repo;
	@Override
	public List<UserDto> getall() throws DataNotExisted {
		if(repo.findAll().isEmpty()) {
			throw new DataNotExisted("No Data Existed");
		}
		List<UserEntity> data=repo.findAll();
		return data.stream()
				.map(UserUtil::convertToDto)
				.collect(Collectors.toList());
	}

}
