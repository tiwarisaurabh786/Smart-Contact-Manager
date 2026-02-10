package com.scm.config;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.scm.entities.Providers;
import com.scm.entities.User;
import com.scm.exception.AppConstant;
import com.scm.repositories.UserRepo;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class OAuthenticationSuccessHandler implements AuthenticationSuccessHandler{

	@Autowired
	private UserRepo userRepo;
	
	Logger logger=LoggerFactory.getLogger(OAuthenticationSuccessHandler.class);
	
	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException {
		 
		 logger.info("Oauth handler");
		 DefaultOAuth2User user=(DefaultOAuth2User)authentication.getPrincipal();
		 logger.info(user.getName());
		 user.getAttributes().forEach((key,value) ->{
			 logger.info("{} => {}",key,value);
		 });
		 logger.info(user.getAuthorities().toString());
		 
		 String email=user.getAttribute("email").toString();
		 String name=user.getAttribute("name").toString();
		 
		User user1=new User();
		user1.setEmail(email);
		user1.setName(name);
		user1.setPassword("password");
		user1.setUserId(UUID.randomUUID().toString());
		user1.setProvider(Providers.GOOGLE);
		user1.setEnabled(true);
		user1.setEmailVerified(true);
		user1.setProviderUserId(user.getName());
		user1.setRoleList(List.of(AppConstant.ROLE_USER));
		user1.setAbout("This account is created using google oauth2 login...");
		
		User user2=userRepo.findByEmail(email).orElse(null);
		if (user2==null)
		{
			userRepo.save(user1);
			logger.info("User Saved using oauth2 successfully..."+email);
		}
		if (user2 != null) logger.info("user is already there in data base..."+user2.getName());
		new DefaultRedirectStrategy().sendRedirect(request, response, "/user/dashboard");
	}

}
