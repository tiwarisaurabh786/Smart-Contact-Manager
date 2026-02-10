package com.scm.exception;

public class ResourceNotFoundException extends RuntimeException {
    
	private static final long serialVersionUID = 1023815349844898320L;
	public ResourceNotFoundException(String message)
    {
       super(message);	
    }
	public ResourceNotFoundException()
	{
		super("Resource not found exception");
	}
}
