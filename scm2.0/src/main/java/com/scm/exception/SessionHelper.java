package com.scm.exception;

import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpSession;

@Component
public class SessionHelper {
    public static void removeMessage ()
    {
    	try
      {
		  System.out.println("Delete message form session helper class");
		  HttpSession httpSession=((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest().getSession();
	      httpSession.removeAttribute("message");
	  }
	  catch(Exception e)
	  {
		  e.printStackTrace();
	  }
    }
}
