package org.in.co.practice.ms.userdelete.service;

import org.in.co.practice.ms.userdelete.exception.DataNotExisted;

public interface UserService {

	public void delete(String email)throws DataNotExisted;
}
