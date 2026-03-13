package com.EhospitalApp.util;

import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.EhospitalApp.service.JWTService;

import jakarta.servlet.http.HttpServletRequest;

@Component
public class ValidateTokenUtil {
	
	@Autowired
	private  JWTService jwtService;
	
	
	public ResponseEntity<?> validateToken(HttpServletRequest request) {
	    String authHeader = request.getHeader("Authorization");
	    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
	        Map<String, Object> errorResponse = new HashMap<>();
	        errorResponse.put("status", false);
	        errorResponse.put("message", "Authorization header is missing or invalid");
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
	    }
	    
	    String token = authHeader.substring(7);
	    
	    try {
	        if (jwtService.isTokenExpired(token)) {
	            Map<String, Object> errorResponse = new HashMap<>();
	            errorResponse.put("status", false);
	            errorResponse.put("message", "Token has expired. Please login again.");
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
	        }
	        
	        SecretKey sessionKey = jwtService.getSessionKeyFromToken(token);
	        return ResponseEntity.ok(sessionKey);
	        
	    } catch (Exception e) {
	        Map<String, Object> errorResponse = new HashMap<>();
	        errorResponse.put("status", false);
	        errorResponse.put("message", "Invalid token: " + e.getMessage());
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
	    }
	}

}
