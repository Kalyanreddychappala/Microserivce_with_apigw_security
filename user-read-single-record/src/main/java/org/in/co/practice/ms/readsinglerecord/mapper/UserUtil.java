package org.in.co.practice.ms.readsinglerecord.mapper;

import org.in.co.practice.ms.readsinglerecord.dto.UserDto;
import org.in.co.practice.ms.readsinglerecord.entity.UserEntity;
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
