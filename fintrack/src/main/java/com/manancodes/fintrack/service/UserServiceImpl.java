package com.manancodes.fintrack.service;

import java.time.Instant;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.manancodes.fintrack.document.Role;
import com.manancodes.fintrack.document.User;
import com.manancodes.fintrack.dto.UserRegistrationRequest;
import com.manancodes.fintrack.exception.UserAlreadyExistsException;
import com.manancodes.fintrack.repository.UserRepository;
@Service
public class UserServiceImpl implements UserService {
	
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	public UserServiceImpl (UserRepository userRepository,PasswordEncoder passwordEncoder)
	{
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}
	

	@Override
	public User registerUser(UserRegistrationRequest request) {
		String normalisedEmail = request.getEmail().trim().toLowerCase();
		if(userRepository.existsByEmail(normalisedEmail))
		{
			throw new UserAlreadyExistsException("An account with this email already exists");
		}
		if(!request.getPassword().equals(request.getConfirmPassword()))
		{
			throw new IllegalArgumentException("Password and confirm password do not match");
		}
		Instant now = Instant.now();
		User user = new User();
		user.setFullName(request.getFullName());
		user.setEmail(request.getEmail());
		user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
		user.setRole(Role.USER);
		user.setEnabled(true);
		user.setCreatedAt(now);
		user.setUpdatedAt(now);
		return userRepository.save(user);
	}

}
