package com.codeGroup.IO.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor(staticName ="build")
@NoArgsConstructor
public class UserRequest {
	@NotNull(message = "name  should not  be  null")
	    private String name;
	@Email(message = "invalid  email  id ")
	    private String email;
	@Pattern(regexp = "^[6-9]\\d{9}$",
		      message = "Mobile number must be a valid 10-digit Indian number")
	@NotNull
	    private String mobileNo;
	@NotNull
	    private String gender;
	
	    private String nationality;
	   
}
