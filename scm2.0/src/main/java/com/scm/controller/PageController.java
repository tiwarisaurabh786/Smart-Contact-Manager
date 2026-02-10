package com.scm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.fasterxml.jackson.annotation.JsonCreator.Mode;
import com.scm.entities.User;
import com.scm.exception.Message;
import com.scm.exception.MessageType;
import com.scm.forms.UserForm;
import com.scm.services.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class PageController {
    
	@RequestMapping("/home")
	public String home()
	{
		return "home";
	}
	
	@GetMapping("/contact")
	public String contact ()
	{
		return "contact";
	}
	
	@GetMapping("/login")
	public String login()
	{
		return "login";
	}
	
	@GetMapping("/register")
	public String register(Model model)
	{
		model.addAttribute("userForm", new UserForm());
		return "register";
	}
	
	@RequestMapping("/about")
	public String about()
	{
		return "about";
	}
	@RequestMapping("/services")
	public String services()
	{
		return "services";
	}
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/do-register")
	public String doRegister(@Valid @ModelAttribute UserForm userForm,BindingResult bindingResult,HttpSession httpSession)
	{
//		User user=User.builder().
//		name(userForm.getName())
//		.password(userForm.getPassword())
//		.about(userForm.getAbout())
//		.email(userForm.getEmail())
//		.phoneNumber(userForm.getPhoneNumber())
//		.profilePic("")
//		.build();
		if (bindingResult.hasErrors())
		{
			return "register";
		}
		User user=new User();
		user.setName(userForm.getName());
		user.setAbout(userForm.getAbout());
		user.setEmail(userForm.getEmail());
		user.setPassword(userForm.getPassword());
		user.setPhoneNumber(userForm.getPhoneNumber());
		user.setProfilePic("");
		user.setEnabled(false);
		
		userService.saveUser(user);
		Message message=Message.builder().content("Registration successfull").type(MessageType.green).build();
		httpSession.setAttribute("message",message);
		
		return "redirect:/register";
	}
}
