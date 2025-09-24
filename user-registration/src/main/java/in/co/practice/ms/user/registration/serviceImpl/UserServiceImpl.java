package in.co.practice.ms.user.registration.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import in.co.practice.ms.user.registration.dto.UserDto;
import in.co.practice.ms.user.registration.entity.UserEntity;
import in.co.practice.ms.user.registration.exception.DataAlreadyExisted;
import in.co.practice.ms.user.registration.repo.UserRepository;
import in.co.practice.ms.user.registration.service.UserService;
import in.co.practice.ms.user.registration.util.UserUtil;
@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private PasswordEncoder encoder;
	@Autowired
	private UserRepository repo;
	@Override
	public UserDto create(UserDto dto) throws DataAlreadyExisted {
		if(repo.findById(dto.getEmail()).isPresent()) {
			throw new DataAlreadyExisted("User Details already Existed");
		}
		
		UserEntity add=UserUtil.convertToEntity(dto);
		add.setPassword(encoder.encode(dto.getPassword()));
		return UserUtil.convertToDto(repo.save(add));
	}

}
