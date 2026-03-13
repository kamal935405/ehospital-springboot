package com.EhospitalApp.util;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

import org.springframework.stereotype.Service;

import com.EhospitalApp.dto.PatientAdmissionProjection;
import com.EhospitalApp.dto.PatientSearchProjection;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;


@Service
public class EncryptionService {
	
	private final ObjectMapper objectMapper;
    
    
    public EncryptionService() {
    	
        this.objectMapper = new ObjectMapper();
        
        this.objectMapper.registerModule(new JavaTimeModule());
       
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }
	
	
	public String encryptData(String data, SecretKey sessionKey) {
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            byte[] iv = new byte[12];
            java.security.SecureRandom random = new java.security.SecureRandom();
            random.nextBytes(iv);
            
            GCMParameterSpec parameterSpec = new GCMParameterSpec(128, iv);
            cipher.init(Cipher.ENCRYPT_MODE, sessionKey, parameterSpec);
            
            byte[] encryptedData = cipher.doFinal(data.getBytes());
            
            // Combine IV + encrypted data
            byte[] combined = new byte[iv.length + encryptedData.length];
            System.arraycopy(iv, 0, combined, 0, iv.length);
            System.arraycopy(encryptedData, 0, combined, iv.length, encryptedData.length);
            
            return Base64.getEncoder().encodeToString(combined);
        } catch (Exception e) {
            throw new RuntimeException("Failed to encrypt data", e);
        }
    }

	public String decryptDataParam(String encryptedData, SecretKey sessionKey) {
		try {

			if (encryptedData == null || encryptedData.isEmpty()) {
				throw new IllegalArgumentException("Encrypted data is null or empty");
			}

			// Clean and prepare the Base64 input
			encryptedData = encryptedData.trim().replace(" ", "+");

			byte[] combined = Base64.getDecoder().decode(encryptedData);

			byte[] iv = new byte[12];
			byte[] encryptedBytes = new byte[combined.length - 12];
			System.arraycopy(combined, 0, iv, 0, 12);
			System.arraycopy(combined, 12, encryptedBytes, 0, encryptedBytes.length);

			Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
			GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv);
			cipher.init(Cipher.DECRYPT_MODE, sessionKey, gcmSpec);

			byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
			return new String(decryptedBytes);
		} catch (Exception e) {	
			throw new RuntimeException("Error decrypting data param", e);
		}
	}
	
	
	public String encryptDataBytes(byte[] data, SecretKey sessionKey) {
	    try {
	        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
	        byte[] iv = new byte[12];
	        SecureRandom secureRandom = new SecureRandom();
	        secureRandom.nextBytes(iv);

	        GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv);
	        cipher.init(Cipher.ENCRYPT_MODE, sessionKey, gcmSpec);

	        byte[] encryptedBytes = cipher.doFinal(data);

	        // Combine IV and encrypted bytes
	        byte[] combined = new byte[iv.length + encryptedBytes.length];
	        System.arraycopy(iv, 0, combined, 0, iv.length);
	        System.arraycopy(encryptedBytes, 0, combined, iv.length, encryptedBytes.length);

	        return Base64.getEncoder().encodeToString(combined);
	    } catch (Exception e) {
	        throw new RuntimeException("Error encrypting response", e);
	    }
	}

	
	public String encryptDataParam(Object data, SecretKey sessionKey) {
        try {
            // Step 1: Serialize object to JSON
            String jsonData = objectMapper.writeValueAsString(data);

            // Step 2: Prepare cipher for AES/GCM/NoPadding
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            byte[] iv = new byte[12]; // 96-bit IV is recommended for GCM
            new SecureRandom().nextBytes(iv);

            GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv); // 128-bit auth tag
            cipher.init(Cipher.ENCRYPT_MODE, sessionKey, gcmSpec);

            // Step 3: Encrypt
            byte[] encryptedBytes = cipher.doFinal(jsonData.getBytes());

            // Step 4: Combine IV + ciphertext
            byte[] combined = new byte[iv.length + encryptedBytes.length];
            System.arraycopy(iv, 0, combined, 0, iv.length);
            System.arraycopy(encryptedBytes, 0, combined, iv.length, encryptedBytes.length);

            // Step 5: Return Base64 encoded result
            return Base64.getEncoder().encodeToString(combined);

        } catch (Exception e) {
            throw new RuntimeException("Error encrypting data", e);
        }
    }


	public String encryptData(List<PatientSearchProjection> patients, SecretKey sessionKey) {
	    try {
	        // Step 1: Serialize the patient list to JSON
	        String jsonData = objectMapper.writeValueAsString(patients);

	        // Step 2: Prepare AES/GCM/NoPadding cipher
	        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");

	        byte[] iv = new byte[12]; // GCM recommended 12-byte IV
	        new SecureRandom().nextBytes(iv);

	        GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv); // 128-bit auth tag length
	        cipher.init(Cipher.ENCRYPT_MODE, sessionKey, gcmSpec);

	        // Step 3: Encrypt JSON data
	        byte[] encryptedBytes = cipher.doFinal(jsonData.getBytes(StandardCharsets.UTF_8));

	        // Step 4: Combine IV + ciphertext
	        byte[] combined = new byte[iv.length + encryptedBytes.length];
	        System.arraycopy(iv, 0, combined, 0, iv.length);
	        System.arraycopy(encryptedBytes, 0, combined, iv.length, encryptedBytes.length);

	        // Step 5: Encode to Base64 and return
	        return Base64.getEncoder().encodeToString(combined);

	    } catch (Exception e) {
	        throw new RuntimeException("Error encrypting patient data", e);
	    }
	}

	public String encryptDataAdmissions(List<PatientAdmissionProjection> admissions, SecretKey sessionKey) {
	    try {
	        // Step 1: Serialize the admission list to JSON
	        String jsonData = objectMapper.writeValueAsString(admissions);

	        // Step 2: Prepare AES/GCM/NoPadding cipher
	        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");

	        byte[] iv = new byte[12]; // Recommended 12-byte IV for GCM
	        new SecureRandom().nextBytes(iv);

	        GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv); // 128-bit auth tag
	        cipher.init(Cipher.ENCRYPT_MODE, sessionKey, gcmSpec);

	        // Step 3: Encrypt JSON data
	        byte[] encryptedBytes = cipher.doFinal(jsonData.getBytes(StandardCharsets.UTF_8));

	        // Step 4: Combine IV + ciphertext
	        byte[] combined = new byte[iv.length + encryptedBytes.length];
	        System.arraycopy(iv, 0, combined, 0, iv.length);
	        System.arraycopy(encryptedBytes, 0, combined, iv.length, encryptedBytes.length);

	        // Step 5: Encode to Base64 and return
	        return Base64.getEncoder().encodeToString(combined);

	    } catch (Exception e) {
	        throw new RuntimeException("Error encrypting patient admission data", e);
	    }
	}




}
