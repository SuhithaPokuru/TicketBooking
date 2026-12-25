package com.cat.exception;

public class TouristNotFoundException extends RuntimeException
{
	//constructor
	public TouristNotFoundException(String msg)
	{
		super(msg);
	}
}
