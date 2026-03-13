package com.EhospitalApp.security;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import com.EhospitalApp.models.NewPatient;
import com.EhospitalApp.models.PatientDetails;
import com.EhospitalApp.repo.NewPatientRepository;
import com.EhospitalApp.repo.PatientDetailsRepository;
import com.EhospitalApp.service.AbhaLoginService;
import com.EhospitalApp.service.OtpService;

@Component
public class OtpAuthenticationProvider implements AuthenticationProvider {

	
	@Autowired
	private PatientDetailsRepository patientDetailsRepository;
	
	@Autowired
	private NewPatientRepository newPatientRepository;
	
	@Autowired
	private OtpService otpService;
	
	@Autowired
	private AbhaLoginService abhaLoginService;
	
    final String client_id="CLI-7F9A2B4C";
	
	final String client_secret="SEC-3D8E1F7A5C9B2D4E6F8A1B3C5D7E9F2A4";

	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
	    String mobileNumber = authentication.getName();
	    String otp = authentication.getCredentials().toString();
	   

	    OtpAuthenticationToken authToken = (OtpAuthenticationToken) authentication;
	    
	    
	    if ("API_ACCESS".equals(authToken.getPatientType())) {
	    	   if (mobileNumber.equals(client_id) && otp.equals(client_secret)) {	
	              
	    		   return new OtpAuthenticationToken(mobileNumber,null , otp,"API_ACCESS");
	           }
	           throw new BadCredentialsException("Invalid client credentials");
	    	
	    }
	    
	    
	    
	    if ("ABHA".equals(authToken.getPatientType())) {
	        Map<String, Object> abhaResponse = abhaLoginService.verifyAbhaOtp(
	            authToken.getAbdmToken(),
	            authToken.getTxnId(),
	            authToken.getCredentials().toString()
	        );
	        
	        // Create authenticated ABHA token
	        OtpAuthenticationToken authenticatedToken = new OtpAuthenticationToken(
	                authToken.getPrincipal(),
	                authToken.getUhid(),
	                authToken.getCredentials(),
	                "ABHA",
	                "ABHA",
	                authToken.getTxnId(),
	                authToken.getAbdmToken(),
	                List.of(new SimpleGrantedAuthority("ROLE_PATIENT"))
	            );
	        
	        
	        
	        Map<String, Object> details = new HashMap<>();
            details.put("abdmResponse", abhaResponse);
            authenticatedToken.setDetails(details);
            
            return authenticatedToken;
	    }
	    
	    
	   
	    List<PatientDetails> patients = patientDetailsRepository.findByMobileNo(mobileNumber);

	    if (!patients.isEmpty()) {
	        PatientDetails patient = patients.get(0);
	        boolean isOtpValid = otpService.validateOtp(mobileNumber, otp);
	        if (!isOtpValid) {
	            throw new BadCredentialsException("Invalid or expired OTP.");
	        }
	        // You may want to set authorities/roles here
	        return new OtpAuthenticationToken(patient.getMobileNo(),patient.getRegNo() , otp,"OLD");
	    }

	    
	    NewPatient newPatient = newPatientRepository.findByMobileNo(mobileNumber);
	    if (newPatient != null) {
	        boolean isOtpValid = otpService.validateOtp(mobileNumber, otp);
	        if (!isOtpValid) {
	            throw new BadCredentialsException("Invalid or expired OTP.");
	        }
	        // You may want to set authorities/roles here
	        return new OtpAuthenticationToken(newPatient.getMobileNo(), null, otp,"NEW");
	    }

	    throw new BadCredentialsException("Patient not found with mobile number: " + mobileNumber);
	}

	@Override
	public boolean supports(Class<?> authentication) {
		return OtpAuthenticationToken.class.isAssignableFrom(authentication);
	}

}
