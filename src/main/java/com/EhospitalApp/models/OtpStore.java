package com.EhospitalApp.models;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "otp_store")
public class OtpStore {
	
	    @Id
	    @Column(name = "user_key")
	    private String userKey;

	    @Column(name = "otp")
	    private String otp;

	    @Column(name = "expiry")
	    private LocalDateTime expiry;

	    @Column(name = "resend_count")
	    private int resendCount;

	    @Column(name = "last_resend_time")
	    private LocalDateTime lastResendTime;

	    @Column(name = "lockout_time")
	    private LocalDateTime lockoutTime;

	    @Column(name = "attempts_count")
	    private int attemptsCount;

	    @Column(name = "otp_type")
	    private String otpType;

	    @Column(name = "created_at")
	    private LocalDateTime createdAt = LocalDateTime.now();
	    
	    @Column(name = "is_send")
	    private Boolean isSend = false;

	    public Boolean getIsSend() {
	        return isSend;
	    }

	    public void setIsSend(Boolean isSend) {
	        this.isSend = isSend;
	    }
	    
		public String getUserKey() {
			return userKey;
		}

		public void setUserKey(String userKey) {
			this.userKey = userKey;
		}

		public String getOtp() {
			return otp;
		}

		public void setOtp(String otp) {
			this.otp = otp;
		}

		public LocalDateTime getExpiry() {
			return expiry;
		}

		public void setExpiry(LocalDateTime expiry) {
			this.expiry = expiry;
		}

		public int getResendCount() {
			return resendCount;
		}

		public void setResendCount(int resendCount) {
			this.resendCount = resendCount;
		}

		public LocalDateTime getLastResendTime() {
			return lastResendTime;
		}

		public void setLastResendTime(LocalDateTime lastResendTime) {
			this.lastResendTime = lastResendTime;
		}

		public LocalDateTime getLockoutTime() {
			return lockoutTime;
		}

		public void setLockoutTime(LocalDateTime lockoutTime) {
			this.lockoutTime = lockoutTime;
		}

		public int getAttemptsCount() {
			return attemptsCount;
		}

		public void setAttemptsCount(int attemptsCount) {
			this.attemptsCount = attemptsCount;
		}

		public String getOtpType() {
			return otpType;
		}

		public void setOtpType(String otpType) {
			this.otpType = otpType;
		}

		public LocalDateTime getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}

		

		public OtpStore(String userKey, String otp, LocalDateTime expiry, int resendCount, LocalDateTime lastResendTime,
				LocalDateTime lockoutTime, int attemptsCount, String otpType, LocalDateTime createdAt, Boolean isSend) {
			super();
			this.userKey = userKey;
			this.otp = otp;
			this.expiry = expiry;
			this.resendCount = resendCount;
			this.lastResendTime = lastResendTime;
			this.lockoutTime = lockoutTime;
			this.attemptsCount = attemptsCount;
			this.otpType = otpType;
			this.createdAt = createdAt;
			this.isSend = isSend;
		}

		public OtpStore() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
	    
	    

}
