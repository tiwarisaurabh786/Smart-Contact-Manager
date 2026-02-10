package com.scm.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.scm.entities.User;
import com.scm.exception.Helper;
import com.scm.services.UserService;

@ControllerAdvice
public class RootController {
	
    private Logger logger=LoggerFactory.getLogger(RootController.class); 
	
    @Autowired
    private UserService userService;
    
	@ModelAttribute
	public void addUserLoggedDetails (Model model,Authentication authentication)
	{
		if (authentication==null) return;
	    String username=Helper.getEmailOfLoggedInUser(authentication);
		
	    User user=userService.getUserByEmail(username);
//	   	logger.info(user.getName());
		model.addAttribute("loggedInUser", user);
	    
	}
}
