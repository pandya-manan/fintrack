package com.manancodes.fintrack.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.manancodes.fintrack.document.Role;
import com.manancodes.fintrack.document.User;
import com.manancodes.fintrack.dto.UserRegistrationRequest;
import com.manancodes.fintrack.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
public class UserServiceImplTest {

	@Mock
	private UserRepository userRepository;
	
	@Mock
	private PasswordEncoder passwordEncoder;
	
	private UserServiceImpl userServiceImpl;
	
	@BeforeEach
	void setUp()
	{
		userServiceImpl = new UserServiceImpl(userRepository,passwordEncoder);
	}
	
	private UserRegistrationRequest createRegistrationRequest()
	{
		UserRegistrationRequest request = new UserRegistrationRequest();
		request.setFullName("Manan Pandya");
		request.setEmail("manan@example.com");
		request.setPassword("password12345");
		request.setConfirmPassword("password12345");
		return request;
		
	}
	
	@Test
	void shouldRegisterSuccessfully()
	{
		UserRegistrationRequest request = createRegistrationRequest();
		
		when(userRepository.existsByEmail("manan@example.com")).thenReturn(false);
		
		when(passwordEncoder.encode("password12345")).thenReturn("encoded-password");
		
		when(userRepository.save(any(User.class))).thenAnswer(invocation->invocation.getArgument(0));
		
		User registeredUser = userServiceImpl.registerUser(request);
		
		assertThat(registeredUser.getFullName()).isEqualTo("Manan Pandya");
		
		assertThat(registeredUser.getEmail()).isEqualTo("manan@example.com");
		
		assertThat(registeredUser.getPasswordHash()).isEqualTo("encoded-password");
		
		assertThat(registeredUser.getCreatedAt()).isNotNull();
		
		assertThat(registeredUser.getRole()).isEqualTo(Role.USER);
		
		assertThat(registeredUser.getUpdatedAt()).isNotNull();
		
		verify(userRepository).existsByEmail("manan@example.com");
		
		verify(passwordEncoder).encode("password12345");
		
	}
	
	
	
}
