package com.EhospitalApp.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EhospitalApp.service.JWTService;
import com.EhospitalApp.service.OtpService;
import com.EhospitalApp.service.UserActiveTokenService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private UserActiveTokenService tokenService;
	
	
	@Autowired
	private OtpService otpService;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JWTService jwtService;

	@PostMapping("/logout-all")
	public ResponseEntity<?> logoutAll(@RequestParam String mobile) {
		tokenService.logoutAllDevices(mobile);
		return ResponseEntity.ok(Map.of("status", true, "message", "Logged out from all devices successfully."));
	}

	@PostMapping("/force-login")
	public ResponseEntity<?> forceLogin(@RequestParam String mobile, @RequestParam String otp) {


	    tokenService.logoutAllDevices(mobile);

	
	    String newToken = jwtService.generateToken(mobile);

	    
	    tokenService.saveToken(mobile, newToken);

	  
	    return ResponseEntity.ok(
	            Map.of(
	                    "status", true,
	                    "token", newToken,
	                    "message", "Logged out from all devices. Login successful."
	            )
	    );
	}

}
