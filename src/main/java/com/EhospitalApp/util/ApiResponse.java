package com.EhospitalApp.util;

public class ApiResponse<T> {
	
	
	 private boolean status;
	    private String message;
	    private T data;

	    public ApiResponse() {}

	    public ApiResponse(boolean status, String message, T data) {
	        this.status = status;
	        this.message = message;
	        this.data = data;
	    }

	    // Getters and setters
	    public boolean isStatus() { return status; }
	    public void setStatus(boolean status) { this.status = status; }
	    public String getMessage() { return message; }
	    public void setMessage(String message) { this.message = message; }
	    public T getData() { return data; }
	    public void setData(T data) { this.data = data; }

}
