package com.EhospitalApp.service;

import java.time.Instant;
import java.util.*;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;



@Service
public class AbhaLoginService {

    private final RestTemplate restTemplate = new RestTemplate();

    public Map<String, Object> verifyAbhaOtp(
            String bearerToken,
            String txnId,
            String encryptedOtp
    ) {

        String url = "https://abhasbx.abdm.gov.in/abha/api/v3/profile/login/verify";

        // ---------- HEADERS ----------
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(bearerToken); 
        headers.set("REQUEST-ID", UUID.randomUUID().toString());
        headers.set("TIMESTAMP", Instant.now().toString());

        // ---------- BODY ----------
        Map<String, Object> otpMap = new HashMap<>();
        otpMap.put("txnId", txnId);
        otpMap.put("otpValue", encryptedOtp);

        Map<String, Object> authData = new HashMap<>();
        authData.put("authMethods", List.of("otp"));
        authData.put("otp", otpMap);

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("scope", List.of("abha-login", "aadhaar-verify"));
        requestBody.put("authData", authData);

        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(requestBody, headers);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(url, request, Map.class);

        return response.getBody();
    }
}
