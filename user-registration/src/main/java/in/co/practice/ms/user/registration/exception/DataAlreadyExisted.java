package in.co.practice.ms.user.registration.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DataAlreadyExisted extends Exception {

	private static final long serialVersionUID = 1L;
	
	public String message;
}
