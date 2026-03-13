package com.EhospitalApp.security;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import com.EhospitalApp.models.NewPatient;
import com.EhospitalApp.models.PatientDetails;
import com.EhospitalApp.models.UserActiveToken;
import com.EhospitalApp.repo.NewPatientRepository;
import com.EhospitalApp.repo.PatientDetailsRepository;
import com.EhospitalApp.repo.UserActiveTokenRepo;
import com.EhospitalApp.service.JWTService;
import com.EhospitalApp.service.OtpService;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class OtpAuthenticationFilter extends AbstractAuthenticationProcessingFilter {

	private final JWTService jwtUtil;

	@Autowired
	private PatientDetailsRepository patientDetailsRepository;

	@Autowired
	private NewPatientRepository newPatientRepository;
	
	
	@Autowired
	private UserActiveTokenRepo userActiveTokenRepo;
	
	
	@Autowired
	private OtpService otpService;

	public OtpAuthenticationFilter(AuthenticationManager authenticationManager, JWTService jwtUtil) {
		super(new AntPathRequestMatcher("/login", "POST"));
		setAuthenticationManager(authenticationManager);
		this.jwtUtil = jwtUtil;
	}

	@Override
	public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
			throws AuthenticationException, IOException, ServletException {

		String abhaNumber = request.getParameter("abhaNumber");
		String txnId = request.getParameter("txnId");
		String encryptedOtp = request.getParameter("otp");
		String abdmToken = request.getHeader("ABDM-AUTH");
		
		String user_client_id=request.getParameter("client_id");
		String user_client_secret=request.getParameter("client_secret");
		
		
		if(user_client_id != null && user_client_secret != null) {
			return this.getAuthenticationManager().authenticate(
                    new OtpAuthenticationToken(user_client_id, "", user_client_secret, "API_ACCESS")
            );
			
		}
		
		
		if (abhaNumber != null && txnId != null) {
			if (encryptedOtp == null || abdmToken == null) {
				throw new RuntimeException("ABHA OTP and ABDM token are required");
			}

			 return this.getAuthenticationManager().authenticate(
	                    new OtpAuthenticationToken(abhaNumber, txnId, encryptedOtp, abdmToken, true)
	            );
		}
		
		String mobileNumber = request.getParameter("mobileNumber");
        String uhid = request.getParameter("uhid");
        String otp = request.getParameter("otp");
        
       
        if (mobileNumber == null || otp == null) {
        	throw new RuntimeException("Mobile number and OTP are required");
        }
        
        
        if (uhid != null && !uhid.trim().isEmpty()) {

            PatientDetails patient = patientDetailsRepository.findByRegNo(uhid);

            if (patient == null) {
                throw new RuntimeException("Invalid UHID. Old patient not found.");
            }

            if (!mobileNumber.equals(patient.getMobileNo())) {
                throw new RuntimeException("Mobile number and UHID do not match.");
            }

           

            // Authenticate as OLD PATIENT
            return this.getAuthenticationManager().authenticate(
                    new OtpAuthenticationToken(mobileNumber, uhid, otp, "OLD")
            );
        }
        
        
        NewPatient newPatient = newPatientRepository.findByMobileNo(mobileNumber);

        if (newPatient == null) {
            throw new RuntimeException("Mobile number not registered. New patient not found.");
        }



        // Authenticate as NEW PATIENT (no UHID)
        return this.getAuthenticationManager().authenticate(
                new OtpAuthenticationToken(mobileNumber, null, otp, "NEW")
        );
        
		/*
		 * PatientDetails patient = patientDetailsRepository.findByRegNo(uhid);
		 * 
		 * if (patient == null) { throw new RuntimeException("UHID not found"); }
		 * 
		 * if (!patient.getMobileNo().equals(mobileNumber)) { throw new
		 * RuntimeException("Mobile number and UHID do not match"); }
		 * 
		 * 
		 * OtpAuthenticationToken authRequest = new
		 * OtpAuthenticationToken(mobileNumber,uhid, otp); return
		 * this.getAuthenticationManager().authenticate(authRequest);
		 */
	}

	@Override
	protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response, FilterChain chain,
			Authentication authResult) throws IOException {
		
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");

		OtpAuthenticationToken otpToken = (OtpAuthenticationToken) authResult;
		String mobile = otpToken.getPrincipal().toString();
		String patientType = otpToken.getPatientType();
		
		// Step 1: Check if user already has an active token
	   // UserActiveToken activeToken = userActiveTokenRepo.findById(username).orElse(null);
	    
		/*
		 * if (activeToken != null) { // User already logged in
		 * response.setContentType("application/json");
		 * response.setCharacterEncoding("UTF-8");
		 * 
		 * Map<String, Object> resp = new HashMap<>(); resp.put("status", false);
		 * resp.put("already_logged_in", true); resp.put("message",
		 * "You are already logged in on another device. Logout from all devices to continue."
		 * ); resp.put("allow_force_login", true); resp.put("patient_type", "OLD");
		 * resp.put("token", null);
		 * 
		 * 
		 * 
		 * ObjectMapper mapper = new ObjectMapper();
		 * response.getWriter().write(mapper.writeValueAsString(resp)); return; }
		 */
	    
	    
	    String token = jwtUtil.generateToken(authResult.getName());
	    
	
		/*
		 * UserActiveToken saveToken = new UserActiveToken();
		 * saveToken.setMobile(username); saveToken.setJwtToken(token);
		 * saveToken.setLoginTime(System.currentTimeMillis());
		 * userActiveTokenRepo.save(saveToken);
		 */

	
		
		
		/*
		 * PatientDetails findByRegNo =
		 * patientDetailsRepository.findByRegNo(uhidGlobal); String fullName =
		 * Stream.of( findByRegNo.getFirstName(), findByRegNo.getMiddleName(),
		 * findByRegNo.getLastName() ) .filter(Objects::nonNull) .map(String::trim)
		 * .filter(s -> !s.isEmpty()) .collect(Collectors.joining(" "));
		 */
		
		Map<String, Object> responseBody = new HashMap<>();
		responseBody.put("status", true);
		responseBody.put("token", token);
		responseBody.put("message", "OTP verified. Login successful.");
		responseBody.put("patient_type", patientType);
		
		
		
		  if ("ABHA".equals(patientType)) {
		        
		        Object abdmResponse = authResult.getDetails();
		        if (abdmResponse instanceof Map) {
		            responseBody.put("abdm_response", abdmResponse);
		        }
		        
		    }
		  
		  if ("API_ACCESS".equals(patientType)) {
			  
			    responseBody.put("status", true);
				responseBody.put("token", token);
				responseBody.put("message", "user verified successful.");
				
		  }
		  
		
		
		//responseBody.put("full_name", fullName);
		//responseBody.put("already_logged_in", false);
		//responseBody.put("allow_force_login", false);

		ObjectMapper mapper = new ObjectMapper();
		String json = mapper.writeValueAsString(responseBody);
		response.getWriter().write(json);
	}

	@Override
	protected void unsuccessfulAuthentication(HttpServletRequest request, HttpServletResponse response,
			AuthenticationException failed) throws IOException, ServletException {
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");

		Map<String, Object> responseBody = new HashMap<>();
		responseBody.put("status", false);
		responseBody.put("token", null);
		responseBody.put("message", "Invalid credentials. OTP  verification failed.");
		
		

		ObjectMapper mapper = new ObjectMapper();
		String json = mapper.writeValueAsString(responseBody);
		response.getWriter().write(json);
	}

}
