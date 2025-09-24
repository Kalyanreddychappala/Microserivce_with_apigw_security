package org.in.co.practice.ms.userlogin.repo;

import org.in.co.practice.ms.userlogin.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface UserRepository extends JpaRepository<UserEntity, String> {

}
