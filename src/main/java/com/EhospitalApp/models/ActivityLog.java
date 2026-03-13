package com.EhospitalApp.models;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "activity_log", schema = "public")
public class ActivityLog {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String username;

	@Column(name = "http_method")
	private String httpMethod;

	@Column(name = "endpoint")
	private String endpoint;

	@Column(name = "response_status")
	private int responseStatus;

	@Column(name = "ip_address")
	private String ipAddress;
	
	
	private LocalDateTime timestamp;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getHttpMethod() {
		return httpMethod;
	}

	public void setHttpMethod(String httpMethod) {
		this.httpMethod = httpMethod;
	}

	public String getEndpoint() {
		return endpoint;
	}

	public void setEndpoint(String endpoint) {
		this.endpoint = endpoint;
	}

	public int getResponseStatus() {
		return responseStatus;
	}

	public void setResponseStatus(int responseStatus) {
		this.responseStatus = responseStatus;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public ActivityLog(Long id, String username, String httpMethod, String endpoint, int responseStatus,
			LocalDateTime timestamp, String ipAddress) {
		super();
		this.id = id;
		this.username = username;
		this.httpMethod = httpMethod;
		this.endpoint = endpoint;
		this.responseStatus = responseStatus;
		this.timestamp = timestamp;
		this.ipAddress = ipAddress;
	}

	public ActivityLog() {
		super();
	}

	@Override
	public String toString() {
		return "ActivityLog [id=" + id + ", username=" + username + ", httpMethod=" + httpMethod + ", endpoint="
				+ endpoint + ", responseStatus=" + responseStatus + ", ipAddress=" + ipAddress + "]";
	}

}
