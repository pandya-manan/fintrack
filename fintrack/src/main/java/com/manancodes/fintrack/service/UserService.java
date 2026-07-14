package com.manancodes.fintrack.service;

import com.manancodes.fintrack.document.User;
import com.manancodes.fintrack.dto.UserRegistrationRequest;


public interface UserService {
	
	User registerUser(UserRegistrationRequest request);

}
