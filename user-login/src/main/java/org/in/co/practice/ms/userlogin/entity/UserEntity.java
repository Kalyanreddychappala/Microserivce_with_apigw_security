package org.in.co.practice.ms.userlogin.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="User_Details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {
	@Id
	@Column(name="user_email")
	private String email;
	@Column(name="password")
	private String password;

}
