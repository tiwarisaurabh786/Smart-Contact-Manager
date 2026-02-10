package com.scm.exception;


import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;

public class Helper {

	public static String getEmailOfLoggedInUser(Authentication authentication)
	{
//		AuthenticationPrincipal authenticationPrincipal=(AuthenticationPrincipal)authentication.getPrincipal();
		if (authentication instanceof OAuth2AuthenticationToken)
		{
	      var oAuth2AuthenticationToken=(OAuth2AuthenticationToken)authentication;		
		  var clientId=oAuth2AuthenticationToken.getAuthorizedClientRegistrationId();
		  var oauth2User=(OAuth2User)authentication.getPrincipal();
		  
		  
		  if (clientId.equalsIgnoreCase("google"))
		  {
			  return oauth2User.getAttribute("email").toString();
		  }
		  
		}
		return authentication.getName();
	}
	
	public static String getLinkForEmailVerification (String token)
	{
		String link="http://localhost:8081/auth/verify-email?token="+token;
		return link;
	}
}
