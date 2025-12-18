package com.codeGroup.IO.Advice;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.codeGroup.IO.Exception.UserNotFoundException;

@RestControllerAdvice
public class ApplicationExceptionHandler {
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(MethodArgumentNotValidException.class)
   public  Map<String,String>  handleInvalidArgumentException(MethodArgumentNotValidException ex) {
	   Map<String,String> errorMap=new  HashMap<>();
	   ex.getBindingResult().getFieldErrors().forEach(error ->{
	      errorMap.put(error.getField(),error.getDefaultMessage());
	   });
	   return  errorMap;
   }
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	@ExceptionHandler(UserNotFoundException.class)
	public  Map<String,String> hndleSearchById(UserNotFoundException ee){
		 Map<String,String> errorMap=new  HashMap<>();
		 errorMap.put("error message",ee.getMessage());
		  return  errorMap;
	}
}
