package com.scm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.scm.entities.User;
import com.scm.exception.Message;
import com.scm.exception.MessageType;
import com.scm.repositories.UserRepo;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private UserRepo repo;
	
	@GetMapping("/verify-email")
	public String verifyEmail (@RequestParam("token") String token,HttpSession session)
	{
		User user=repo.findByEmailToken(token).orElse(null);
		if (user!=null)
		{
			if (user.getEmailToken().equalsIgnoreCase(token))
			{
				user.setEmailVerified(true);
				user.setEnabled(true);
				this.repo.save(user);
				session.setAttribute("message", Message.builder().content("Successfully email verified here...").type(MessageType.green).build());
				return "login";
			}
			session.setAttribute("message", Message.builder().content("some went wrong in email verification here...").type(MessageType.red).build());
			return "error-page";
		}
		session.setAttribute("message", Message.builder().content("Something went wrong in email verification here...").type(MessageType.red).build());
		return "error-page";
	}
}
