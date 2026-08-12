package com.petnest.customeException;

public class ApiException extends RuntimeException{
	public ApiException(String msg) {
		super(msg);
	}
}
