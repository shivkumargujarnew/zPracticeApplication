package com.example.demo.exceptionInfo;

public class ResourSeNotFoundException extends RuntimeException {

	  String msg;

	public ResourSeNotFoundException(String msg) {
		super(msg);
		
	}
	  
	  
}
