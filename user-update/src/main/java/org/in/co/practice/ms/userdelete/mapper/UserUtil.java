package org.in.co.practice.ms.userdelete.mapper;

import org.in.co.practice.ms.userdelete.dto.UserDto;
import org.in.co.practice.ms.userdelete.entity.UserEntity;
import org.springframework.beans.BeanUtils;

public class UserUtil {
	
	public static UserEntity convertToEntity(UserDto dto) {
		UserEntity entity=new UserEntity();
		BeanUtils.copyProperties(dto, entity);
		return entity;
	}
	
	
	public static UserDto convertToDto(UserEntity entity) {
		UserDto dto=new UserDto();
		BeanUtils.copyProperties(entity, dto);
		return dto;
	}
}
