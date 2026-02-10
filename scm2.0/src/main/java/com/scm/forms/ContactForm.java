package com.scm.forms;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class ContactForm {

	@NotBlank(message = "Name is required")
	@Size(min=3,message="Min 3 char is required!!!")
	private String name;
	
	@Email(message="Invalid email")
	@NotBlank(message = "Email field is not be blank here")
	private String email;
	
	@NotBlank(message = "Phone number is required")
	@Size(min=8,max=12,message = "Invalid number")
	private String phoneNumber;
	
	@NotBlank(message = "Address is required")
	private String address;
	
	@NotBlank(message = "Description is required here...")
	private String description;
	
	@NotNull(message = "please agree all the trems and conditions before proceeding...")
	private boolean favorite;

	@NotBlank(message = "Description is required here...")
	private String websiteLink;
    
	private String picture;

	@NotBlank(message = "Description is required here...")
	private String linkedInLink;
	
	
	private MultipartFile contactImage;
}
