package com.manancodes.fintrack.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.manancodes.fintrack.dto.UserRegistrationRequest;
import com.manancodes.fintrack.exception.UserAlreadyExistsException;
import com.manancodes.fintrack.service.UserService;

import jakarta.validation.Valid;

@Controller
public class AuthController {
	
	private final UserService userService;


    AuthController(UserService userService) {
        this.userService = userService;
    }
	
	
	@GetMapping("/signup")
	public String showSignupPage(Model model)
	{
		model.addAttribute("registrationRequest",new UserRegistrationRequest());
		return "signup";
	}
	
	
	@PostMapping("/signup")
	public String registerUser(@Valid @ModelAttribute("registrationRequest")UserRegistrationRequest registrationRequest,BindingResult bindingResult)
	{
		if(bindingResult.hasErrors())
		{
			return "signup";
		}
		if(!registrationRequest.getPassword().equals(registrationRequest.getConfirmPassword()))
		{
			bindingResult.rejectValue("confirmPassword", "password.mismatch","Passwords do not match");
			return "signup";
		}
		
		try
		{
			userService.registerUser(registrationRequest);
			
		}
		catch(UserAlreadyExistsException e)
		{
			bindingResult.rejectValue("email", "email.exists",e.getMessage());
			return "signup";
		}
		return "redirect:/login?registered";

	}
	
	

}
