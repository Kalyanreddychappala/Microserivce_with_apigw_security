package org.in.co.practice.ms.readallrecords.repo;

import org.in.co.practice.ms.readallrecords.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface UserRepository extends JpaRepository<UserEntity, String> {

}
