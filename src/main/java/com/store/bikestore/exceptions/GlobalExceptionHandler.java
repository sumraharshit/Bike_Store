package com.store.bikestore.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.store.bikestore.utility.ErrorMessage;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleResourceNotFound(ResourceNotFoundException ex){
    	ErrorMessage error = new ErrorMessage(HttpStatus.NOT_FOUND.value(), "RESOURCE_NOT_FOUND", ex.getMessage());
        return new ResponseEntity<ErrorMessage>( error, HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ErrorMessage> handleUsernameNotFoundException(UsernameNotFoundException ex){
    	ErrorMessage error = new ErrorMessage(HttpStatus.NOT_FOUND.value(), "Username Not Found. Please Sign Up", ex.getMessage());
    	return new ResponseEntity<ErrorMessage>(error,HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(UsernameAlreadyExistsException.class)
    public ResponseEntity<ErrorMessage> handleUsernameAlreadyExistsException(UsernameAlreadyExistsException ex){
    	ErrorMessage error = new ErrorMessage(HttpStatus.NOT_ACCEPTABLE.value(), "Username Already Exists. User a different Username", ex.getMessage());
    	return new ResponseEntity<ErrorMessage>(error,HttpStatus.NOT_ACCEPTABLE);
    }
    
    @ExceptionHandler(AutherizationException.class)
    public ResponseEntity<ErrorMessage> handleAutherizationException(AutherizationException ex){
    	ErrorMessage error = new ErrorMessage(HttpStatus.FORBIDDEN.value(), "No Autherization for user. Please check your request.", ex.getMessage());
    	return new ResponseEntity<ErrorMessage>(error,HttpStatus.FORBIDDEN);
    }
    
    
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorMessage> handleAccessDeniedException(AccessDeniedException ex){
    	ErrorMessage error = new ErrorMessage(HttpStatus.FORBIDDEN.value(),"You dont have permissions for the path", ex.getMessage());
    	return new ResponseEntity<ErrorMessage>(error, HttpStatus.FORBIDDEN);
    }
    
    
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorMessage> handleAutherizationException(Exception ex){
    	ErrorMessage error = new ErrorMessage(HttpStatus.FORBIDDEN.value(), "No Autherization for user. Please check your request.", ex.getMessage());
    	return new ResponseEntity<ErrorMessage>(error,HttpStatus.FORBIDDEN);
    }
}
