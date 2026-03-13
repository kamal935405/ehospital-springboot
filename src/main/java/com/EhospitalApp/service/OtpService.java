package com.EhospitalApp.service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.EhospitalApp.models.OtpStore;
import com.EhospitalApp.repo.OtpStoreRepository;

@Service
public class OtpService {

	private static final SecureRandom random = new SecureRandom();
	private static final int EXPIRE_MINUTES = 5;
	private static final int RESEND_LIMIT = 3;
	private static final int COOLDOWN_SECONDS = 60;

	@Autowired
	private OtpStoreRepository repo;

	public String generateOtp(String key) {
		String otp = generateOtpCode();

		OtpStore entry = new OtpStore();
		entry.setUserKey(key);
		entry.setOtp(otp);
		entry.setOtpType("Login");
		entry.setExpiry(LocalDateTime.now().plusMinutes(EXPIRE_MINUTES));
		entry.setResendCount(0);
		entry.setAttemptsCount(0);
		entry.setLastResendTime(null);
		entry.setLockoutTime(null);

		repo.save(entry);

		return otp;
	}

	public boolean validateOtp(String userKey, String otpToValidate) {

		OtpStore entry = repo.findById(userKey).orElse(null);
		if (entry == null)
			return false;

		// Expired OTP
		if (LocalDateTime.now().isAfter(entry.getExpiry())) {
			repo.delete(entry);
			return false;
		}

		// Too many wrong attempts
		if (entry.getAttemptsCount() >= 5) {
			return false;
		}

		boolean isValid = entry.getOtp().equals(otpToValidate);

		if (isValid) {
			repo.delete(entry);
		} else {
			entry.setAttemptsCount(entry.getAttemptsCount() + 1);
			repo.save(entry);
		}

		return isValid;
	}

	public String resendOtp(String userKey) {

		OtpStore entry = repo.findById(userKey).orElse(null);

		if (entry == null || LocalDateTime.now().isAfter(entry.getExpiry())) {
			return this.generateOtp(userKey);
		}

		if (entry.getLockoutTime() != null && LocalDateTime.now().isBefore(entry.getLockoutTime())) {
			return "You are temporarily locked out due to too many resend attempts. Try again later.";
		}

		if (entry.getLastResendTime() != null
				&& LocalDateTime.now().isBefore(entry.getLastResendTime().plusSeconds(COOLDOWN_SECONDS))) {
			return "Please wait before resending OTP again.";
		}

		if (entry.getResendCount() >= RESEND_LIMIT) {
			entry.setLockoutTime(LocalDateTime.now().plusMinutes(2));
			repo.save(entry);
			return "Too many OTP resend attempts. You are locked out for 2 minutes.\"";
		}
		
		String newOtp = generateOtpCode();

		entry.setOtp(newOtp);
		entry.setExpiry(LocalDateTime.now().plusMinutes(EXPIRE_MINUTES));
		entry.setResendCount(entry.getResendCount() + 1);
		entry.setLastResendTime(LocalDateTime.now());
		entry.setIsSend(false);
		repo.save(entry);

		return entry.getOtp();
	}

	private String generateOtpCode() {
		return String.valueOf(100000 + random.nextInt(900000));
	}
	
	
	@Scheduled(fixedRate = 1800000)
	public void deleteExpiredOtps() {
	    int deleted = repo.deleteExpiredOtps(LocalDateTime.now());
	    System.out.println("Expired OTPs deleted: " + deleted);
	}

}
