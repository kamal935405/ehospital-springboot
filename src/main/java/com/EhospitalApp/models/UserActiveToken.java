package com.EhospitalApp.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_active_tokens", schema = "public")
public class UserActiveToken {

	@Id
	private String mobile;

	@Column(name = "jwt_token")
	private String jwtToken;

	@Column(name = "login_time")
	private long loginTime;

	

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getJwtToken() {
		return jwtToken;
	}

	public void setJwtToken(String jwtToken) {
		this.jwtToken = jwtToken;
	}

	public long getLoginTime() {
		return loginTime;
	}

	public void setLoginTime(long loginTime) {
		this.loginTime = loginTime;
	}

	public UserActiveToken(String mobile, String jwtToken, long loginTime) {
		super();
		this.mobile = mobile;
		this.jwtToken = jwtToken;
		this.loginTime = loginTime;
	}

	public UserActiveToken() {
		super();
		
	}
	
	
	
	
	
	

}
