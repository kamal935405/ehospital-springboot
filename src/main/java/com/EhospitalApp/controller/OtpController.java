package com.EhospitalApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EhospitalApp.service.OtpService;
import com.EhospitalApp.util.ApiResponse;

@RestController
@RequestMapping(""
		+ "")
public class OtpController {
	
	@Autowired
	private OtpService otpService;

	 @PostMapping("/generate")
	    public ResponseEntity<String> generate(@RequestParam("mobileNumber") String mobileNumber) {
	        String otp = otpService.generateOtp(mobileNumber);
	        // TODO: Send OTP via email or SMS
	        return ResponseEntity.ok("OTP sent: " + otp);
	    }
	
	
	 @PostMapping("/validate")
	 public ResponseEntity<ApiResponse<String>> validate(
	         @RequestParam("mobileNumber") String mobileNumber,
	         @RequestParam("otp") String otp) {

	     boolean isValid = otpService.validateOtp(mobileNumber, otp);

	     if (isValid) {
	         ApiResponse<String> response = new ApiResponse<>(
	                 true,
	                 "OTP is valid.",
	                 null
	         );
	         return ResponseEntity.ok(response);
	     } else {
	         ApiResponse<String> response = new ApiResponse<>(
	                 false,
	                 "Invalid or expired OTP.",
	                 null
	         );
	         return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	     }
	 }

	
	
	@PostMapping("/validate-existing")
	public ResponseEntity<ApiResponse<String>> validateExistingUser(
	        @RequestParam("mobileNumber") String mobileNumber,
	        @RequestParam("otp") String otp) {

	    boolean isValid = otpService.validateOtp(mobileNumber, otp);

	    if (isValid) {
	        ApiResponse<String> response = new ApiResponse<>(
	                true,
	                "OTP is valid.",
	                null
	        );
	        return ResponseEntity.ok(response);
	    } else {
	        ApiResponse<String> response = new ApiResponse<>(
	                false,
	                "Invalid or expired OTP.",
	                null
	        );
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	    }
	}

	
	@PostMapping("/resend")
	public ResponseEntity<String> resend(@RequestParam("mobileNumber") String mobileNumber) {
	    String result = otpService.resendOtp(mobileNumber);

	    if (result.startsWith("Too many") || result.startsWith("Please wait") || result.startsWith("You are temporarily")) {
	        return ResponseEntity.badRequest().body(result);
	    }

	    // TODO: Send result (OTP) via email or SMS
	    return ResponseEntity.ok("OTP resent: " + result);
	}


}
