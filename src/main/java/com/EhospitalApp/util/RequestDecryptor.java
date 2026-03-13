package com.EhospitalApp.util;

import java.util.Map;

import javax.crypto.SecretKey;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.EhospitalApp.service.JWTService;


import jakarta.servlet.http.HttpServletRequest;

@Component
public class RequestDecryptor {
	
	@Autowired
    private JWTService jwtService;

    @Autowired
    private EncryptionService encryptionService;

    @Autowired
    private ObjectMapper objectMapper;
    
    
    
    public Map<String, String> decryptRequestData(String data, HttpServletRequest request) {
        try {
            String authHeader = request.getHeader("Authorization");
            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                throw new RuntimeException("Missing or invalid Authorization header");
            }

            String token = authHeader.substring(7);
            SecretKey sessionKey = jwtService.getSessionKeyFromToken(token);
            String decryptedJson = encryptionService.decryptDataParam(data, sessionKey);

            return objectMapper.readValue(decryptedJson, new TypeReference<Map<String, String>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Failed to decrypt request data", e);
        }
    }
    
    public SecretKey getSessionKeyFromRequest(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);
        return jwtService.getSessionKeyFromToken(token);
    }

}
