package com.EhospitalApp.security;

import java.util.Collection;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

public class OtpAuthenticationToken extends AbstractAuthenticationToken{
	
	    private final Object principal; 
	    private final Object uhid;
	    private Object credentials; 
	    private final String patientType;
	    
	    
	    private final String loginType; 
	    private final String txnId;
	    private final String abdmToken;

		/*
		 * public OtpAuthenticationToken(Object mobileNumber,Object uhid, Object
		 * otp,String patientType) { super(null); this.principal = mobileNumber;
		 * this.uhid = uhid; this.credentials = otp; this.patientType=patientType;
		 * setAuthenticated(false); }
		 * 
		 * public OtpAuthenticationToken(Object principal,Object uhid, Object
		 * credentials,String patientType, Collection<? extends GrantedAuthority>
		 * authorities) { super(authorities); this.principal = principal; this.uhid =
		 * uhid; this.credentials = credentials; this.patientType=patientType;
		 * super.setAuthenticated(true); }
		 */
	    
	    
	    
	    public OtpAuthenticationToken(
	            Object mobileNumber,
	            Object uhid,
	            Object otp,
	            String patientType
	    ) {
	        super(null);
	        this.principal = mobileNumber;
	        this.uhid = uhid;
	        this.credentials = otp;
	        this.patientType = patientType;
	        this.loginType = "OTP";
	        this.txnId = null;
	        this.abdmToken = null;
	        setAuthenticated(false);
	    }
	    
	    
	    public OtpAuthenticationToken(
	            String abhaNumber,
	            String txnId,
	            String encryptedOtp,
	            String abdmToken,
	            boolean abhaLogin
	    ) {
	        super(null);
	        this.principal = abhaNumber;
	        this.uhid = null;
	        this.credentials = encryptedOtp;
	        this.patientType = "ABHA";
	        this.loginType = "ABHA";
	        this.txnId = txnId;
	        this.abdmToken = abdmToken;
	        setAuthenticated(false);
	    }

	    public OtpAuthenticationToken(
	            Object principal,
	            Object uhid,
	            Object credentials,
	            String patientType,
	            String loginType,
	            String txnId,
	            String abdmToken,
	            Collection<? extends GrantedAuthority> authorities
	    ) {
	        super(authorities);
	        this.principal = principal;
	        this.uhid = uhid;
	        this.credentials = credentials;
	        this.patientType = patientType;
	        this.loginType = loginType;
	        this.txnId = txnId;
	        this.abdmToken = abdmToken;
	        super.setAuthenticated(true);
	    }

	    @Override
	    public Object getCredentials() {
	        return credentials;
	    }

	    @Override
	    public Object getPrincipal() {
	        return principal;
	    }
	    
	    
	    public Object getUhid() {
	        return uhid;
	    }
	    
	    
	    public String getPatientType() {
	        return patientType;
	    }
	    
	    public String getLoginType() {
	        return loginType;
	    }

	    public String getTxnId() {
	        return txnId;
	    }

	    public String getAbdmToken() {
	        return abdmToken;
	    }
}
