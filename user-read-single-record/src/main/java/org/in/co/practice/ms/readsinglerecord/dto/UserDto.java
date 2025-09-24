package org.in.co.practice.ms.readsinglerecord.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
	
	private String email;
	private String password;
	private String fname;
	private String lname;
	private long phno;
	private Date dob;

}
