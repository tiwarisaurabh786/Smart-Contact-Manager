package com.scm.forms;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@NoArgsConstructor
@ToString
@AllArgsConstructor
public class UserForm {
    
	@NotBlank(message = "Username is Required here!!!")
	@Size(min=3,message="Min 3 char is required!!!")
	private String name;
	
	@Email(message = "Invalid email address!!!")
	@NotBlank(message = "Not blank !!!")
	private String email;
	
	@NotBlank(message="password is required here!!!")
	@Size(min=6, message ="Min 6 char is required!!!")
	private String password;
	
	@NotBlank(message="about is reuqired here!!!")
	private String about;
	
	@Size(min=8,max=12,message = "Invalid number")
	private String phoneNumber;
}
