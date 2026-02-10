package com.scm.config;

import java.util.Iterator;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.scm.entities.User;
import com.scm.exception.ResourceNotFoundException;
import com.scm.repositories.UserRepo;

@Service
public class SecurityCustomUserDetailService implements UserDetailsService {


	Logger logger=LoggerFactory.getLogger(SecurityCustomUserDetailService.class);
	
	
	@Autowired
	private UserRepo userRepo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	      System.out.println("USERNAME IS HERE..."+username);
		  User demo=userRepo.findByEmail(username).get();
		  List<String> demoRoleList=demo.getRoleList();
		   for (String string : demoRoleList) {
			  System.out.println("Role :"+string);
		   }
	      System.out.println("here's is the encoded details "+demo.getEmail()+" "+demo.getPassword());
		return userRepo.findByEmail(username).
	    		orElseThrow(()-> new ResourceNotFoundException("User not found exception here... we cannot find the user here"));	
	}

	
}
