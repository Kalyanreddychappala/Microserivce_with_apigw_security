package org.in.co.practice.ms.readsinglerecord.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DataNotExisted extends Exception {

	private static final long serialVersionUID = 1L;
	
	public String message;
}
