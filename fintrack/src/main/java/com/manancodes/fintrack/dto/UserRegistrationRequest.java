package com.manancodes.fintrack.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserRegistrationRequest {
	
	@NotBlank(message="Full Name is Required")
	@Size(min=3, max=20, message="Full name must be between 3 and 20 characters in length")
	private String fullName;
	
	@NotBlank(message="Email is Required")
	@Email(message="Enter a valid email addresss")
	private String email;
	
	@NotBlank(message="Password is required")
	@Size(min=8,max=72,message="Password must be 8 and 72 characters in length")
	private String password;
	
	@NotBlank(message="Please confirm your password")
	private String confirmPassword;
	
	public UserRegistrationRequest()
	{
		
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getConfirmPassword() {
		return confirmPassword;
	}

	public void setConfirmPassword(String confirmPassword) {
		this.confirmPassword = confirmPassword;
	}

	public UserRegistrationRequest(
			@NotBlank(message = "Full Name is Required") @Size(min = 3, max = 20, message = "Full name must be between 3 and 20 characters in length") String fullName,
			@NotBlank(message = "Email is Required") @Email(message = "Enter a valid email addresss") String email,
			@NotBlank(message = "Password is required") @Size(min = 8, max = 72, message = "Password must be 8 and 72 characters in length") String password,
			@NotBlank(message = "Please confirm your password") String confirmPassword) {
		this.fullName = fullName;
		this.email = email;
		this.password = password;
		this.confirmPassword = confirmPassword;
	}
	
	

}
