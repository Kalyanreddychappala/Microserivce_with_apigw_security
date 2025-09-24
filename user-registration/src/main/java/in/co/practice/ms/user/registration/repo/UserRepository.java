package in.co.practice.ms.user.registration.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.co.practice.ms.user.registration.entity.UserEntity;
@Repository
public interface UserRepository extends JpaRepository<UserEntity, String> {

}
