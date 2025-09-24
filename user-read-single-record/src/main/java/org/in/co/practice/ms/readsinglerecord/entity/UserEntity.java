package org.in.co.practice.ms.readsinglerecord.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Table(name="user_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {
	@Id
	@Column(name="user_email")
	private String email;
	private String password;
	@Column(name="first_name")
	private String fname;
	@Column(name="last_name")
	private String lname;
	private long phno;
	private Date dob;

}
