package org.in.co.practice.ms.userdelete.serviceImpl;

import org.in.co.practice.ms.userdelete.exception.DataNotExisted;
import org.in.co.practice.ms.userdelete.repo.UserRepository;
import org.in.co.practice.ms.userdelete.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepository repo;

	@Override
	public void delete(String email) throws DataNotExisted {
	if(repo.findById(email).isEmpty()) {
		throw new DataNotExisted("No user Existed: "+email);
	}
	repo.deleteById(email);

	}

}
