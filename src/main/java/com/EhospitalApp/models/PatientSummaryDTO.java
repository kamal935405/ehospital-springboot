package com.EhospitalApp.models;

public class PatientSummaryDTO {
	
	private String regNo;
    private String mobile;
    private String name;
    private String address;
    private String emailAddress;
    private String gender;

    
    // Constructor
    public PatientSummaryDTO(String regNo, String mobile, String name,String address,String emailAddress,String gender) {
        this.regNo = regNo;
        this.mobile = mobile;
        this.name = name;
        this.address = address;
		this.emailAddress = emailAddress;
		this.gender = gender;
    }

    // Getters and Setters
    
    public String getRegNo() {
        return regNo;
    }

    public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
