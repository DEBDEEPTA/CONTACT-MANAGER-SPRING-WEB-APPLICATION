package com.app.cm.helper;

public class ResoureNotFoundException extends RuntimeException {

	public ResoureNotFoundException(String message)
	{
		super(message);
	}
	
	public ResoureNotFoundException()
	{
		super("Resource Not Found");
	}
}
