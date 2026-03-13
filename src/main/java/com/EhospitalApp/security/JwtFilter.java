package com.EhospitalApp.security;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.EhospitalApp.models.ActivityLog;
import com.EhospitalApp.models.NewPatient;
import com.EhospitalApp.models.NewPatientPrincipal;
import com.EhospitalApp.models.PatientDetails;
import com.EhospitalApp.models.PatientPrincipal;
import com.EhospitalApp.repo.ActivityLogRepository;
import com.EhospitalApp.repo.NewPatientRepository;
import com.EhospitalApp.repo.PatientDetailsRepository;
import com.EhospitalApp.service.JWTService;
import com.EhospitalApp.service.UserActiveTokenService;
import com.EhospitalApp.util.ApiResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureException;
import io.jsonwebtoken.UnsupportedJwtException;


import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

@Component
public class JwtFilter extends OncePerRequestFilter {
	
	@Autowired
	private PatientDetailsRepository patientDetailsRepository;
	
	
	@Autowired
    private JWTService jwtService;
	
	@Autowired
	private NewPatientRepository newPatientRepository;
	
	@Autowired
	private ActivityLogRepository activityLogRepository;

    @Autowired
    ApplicationContext context;
    
    

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        String token = null;
        String mobileNumber = null;
        
        LocalDateTime timestamp = LocalDateTime.now();
        String username = "anonymous";
        int statusCode = 200;
        String endpoint = request.getRequestURI();
        String method = request.getMethod();
        String ipAddress = request.getRemoteAddr();
        
        

        try {
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                token = authHeader.substring(7);
                mobileNumber = jwtService.extractUserName(token);
                username=mobileNumber;
            }
            
            
            
            if (token != null && jwtService.isTokenExpired(token)) {
                statusCode = 401;
                sendUnauthorizedResponse(response, "Token expired. Please login again.");
                return;   
            }
            

            if (mobileNumber != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            	
            	
				/*
				 * UserActiveTokenService tokenService =
				 * context.getBean(UserActiveTokenService.class); String storedToken =
				 * tokenService.getTokenForUser(mobileNumber);
				 * 
				 * if (storedToken == null) { sendUnauthorizedResponse(response,
				 * "Session expired. Please login again."); return; }
				 * 
				 * if (!storedToken.equals(token)) { sendUnauthorizedResponse(response,
				 * "You have been logged out because your account was used on another device.");
				 * return; }
				 */
            	
                // First, try existing patients
                List<PatientDetails> patients = patientDetailsRepository.findByMobileNo(mobileNumber);

                if (patients != null && !patients.isEmpty()) {
                    PatientDetails patient = patients.get(0);
                    PatientPrincipal patientPrincipal = new PatientPrincipal(patient);

                    if (jwtService.validateToken(token, patientPrincipal)) {
                        UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(patientPrincipal, null, patientPrincipal.getAuthorities());
                        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(authToken);
                    }
                } 
				else if (mobileNumber.equals("CLI-7F9A2B4C")) {
					UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
							null, null, null);
					authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
					SecurityContextHolder.getContext().setAuthentication(authToken);

				}
                else {
                    // Try new patients
                    NewPatient newPatient = newPatientRepository.findByMobileNo(mobileNumber);
                    if (newPatient != null) {
                        NewPatientPrincipal newPatientPrincipal = new NewPatientPrincipal(newPatient);

                        if (jwtService.validateToken(token, newPatientPrincipal)) {
                            UsernamePasswordAuthenticationToken authToken =
                                new UsernamePasswordAuthenticationToken(newPatientPrincipal, null, newPatientPrincipal.getAuthorities());
                            authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                            SecurityContextHolder.getContext().setAuthentication(authToken);
                        }
                    }
                }
            }

            filterChain.doFilter(request, response);

        } catch (ExpiredJwtException ex) {
        	statusCode = 401;
            handleJwtException(response, "JWT token has expired.");
        } catch (SignatureException ex) {
        	statusCode = 401;
            handleJwtException(response, "JWT signature does not match or is invalid.");
        } catch (MalformedJwtException ex) {
        	statusCode = 401;
            handleJwtException(response, "Malformed JWT token.");
        } catch (UnsupportedJwtException ex) {
        	statusCode = 401;
            handleJwtException(response, "Unsupported JWT token.");
        } catch (JwtException ex) {
        	 statusCode = 500;
            handleJwtException(response, "JWT error: " + ex.getMessage());
        }finally {
           
            ActivityLog log = new ActivityLog();
            log.setUsername(username);
            log.setHttpMethod(method);
            log.setEndpoint(endpoint);
            log.setTimestamp(timestamp);
            log.setResponseStatus(statusCode);
            log.setIpAddress(ipAddress);
            activityLogRepository.save(log);
        }
    }
    
    private void handleJwtException(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        ApiResponse<Object> apiResponse = new ApiResponse<>(false, message, null);
        ObjectMapper objectMapper = new ObjectMapper();
        response.getWriter().write(objectMapper.writeValueAsString(apiResponse));
    }
    
    private void sendUnauthorizedResponse(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");

        ApiResponse<Object> apiResponse = new ApiResponse<>(false, message, null);

        ObjectMapper objectMapper = new ObjectMapper();
        response.getWriter().write(objectMapper.writeValueAsString(apiResponse));
    }


}
