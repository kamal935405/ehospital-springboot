package com.EhospitalApp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.EhospitalApp.util.ApiResponse;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureException;
import io.jsonwebtoken.UnsupportedJwtException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	
	 @ExceptionHandler(Exception.class)
	    public ResponseEntity<ApiResponse<Object>> handleAllExceptions(Exception ex) {
	        ApiResponse<Object> response = new ApiResponse<>(
	            false,
	            ex.getMessage(),
	            null
	        );
	        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	    }

	    @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class)
	    public ResponseEntity<ApiResponse<Object>> handleDataIntegrityViolationException(org.springframework.dao.DataIntegrityViolationException ex) {
	        ApiResponse<Object> response = new ApiResponse<>(
	            false,
	            "Data integrity violation: " + ex.getRootCause().getMessage(),
	            null
	        );
	        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	    }

	    @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<ApiResponse<Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
	        ApiResponse<Object> response = new ApiResponse<>(
	            false,
	            "Validation error: " + ex.getBindingResult().getAllErrors().get(0).getDefaultMessage(),
	            null
	        );
	        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	    }
	    
	    @ExceptionHandler(ExpiredJwtException.class)
	    public ResponseEntity<ApiResponse<Object>> handleExpiredJwtException(ExpiredJwtException ex) {
	        ApiResponse<Object> response = new ApiResponse<>(false, "JWT token has expired.", null);
	        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
	    }

	    @ExceptionHandler(SignatureException.class)
	    public ResponseEntity<ApiResponse<Object>> handleSignatureException(SignatureException ex) {
	        ApiResponse<Object> response = new ApiResponse<>(false, "JWT signature does not match or is invalid.", null);
	        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
	    }

	    @ExceptionHandler(MalformedJwtException.class)
	    public ResponseEntity<ApiResponse<Object>> handleMalformedJwtException(MalformedJwtException ex) {
	        ApiResponse<Object> response = new ApiResponse<>(false, "Malformed JWT token.", null);
	        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	    }

	    @ExceptionHandler(UnsupportedJwtException.class)
	    public ResponseEntity<ApiResponse<Object>> handleUnsupportedJwtException(UnsupportedJwtException ex) {
	        ApiResponse<Object> response = new ApiResponse<>(false, "Unsupported JWT token.", null);
	        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	    }

	    @ExceptionHandler(JwtException.class)
	    public ResponseEntity<ApiResponse<Object>> handleJwtException(JwtException ex) {
	        ApiResponse<Object> response = new ApiResponse<>(false, "JWT error: " + ex.getMessage(), null);
	        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
	    }

}
