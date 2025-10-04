package com.driving.basicSecurity.BookMangment.expectionhandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobaleExpectionhanddler {
@ExceptionHandler(UserDefineExpection.class)
	public ResponseEntity<Object> handleBookNotFound(UserDefineExpection bk ,WebRequest req ){
	
		Map<String,Object> body= new HashMap();
		body.put("timestamp",LocalDateTime.now() );
		body.put("status", HttpStatus.NOT_FOUND.value());
		body.put("error", "Book NptFound");
		body.put("message", bk.getMessage());
         body.put("Path",req.getDescription(false) );
	return new ResponseEntity<>(body,HttpStatus.NOT_FOUND);
	}
		
	
}
