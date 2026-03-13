package com.EhospitalApp.dto;

public class PatientDischargeDTO {
	
	
	 private Long ipdAdmissionId;
	    private String regNo;
	    private Integer wardId;
	    private String wardName;
	    private String healthId;
	    private String healthIdNo;
	    private String gender;
	    private String mobileNo;
	    private String name;
	    private String admDate;
	    private String age;
	    private String releaseDate;

	    // Constructor, getters, setters...
	    public PatientDischargeDTO(Long ipdAdmissionId, String regNo, Integer wardId, String wardName,
	                              String healthId, String healthIdNo, String gender, String mobileNo,
	                              String name, String admDate, String age, String releaseDate) {
	        this.ipdAdmissionId = ipdAdmissionId;
	        this.regNo = regNo;
	        this.wardId = wardId;
	        this.wardName = wardName;
	        this.healthId = healthId;
	        this.healthIdNo = healthIdNo;
	        this.gender = gender;
	        this.mobileNo = mobileNo;
	        this.name = name;
	        this.admDate = admDate;
	        this.age = age;
	        this.releaseDate = releaseDate;
	    }

		public Long getIpdAdmissionId() {
			return ipdAdmissionId;
		}

		public void setIpdAdmissionId(Long ipdAdmissionId) {
			this.ipdAdmissionId = ipdAdmissionId;
		}

		public String getRegNo() {
			return regNo;
		}

		public void setRegNo(String regNo) {
			this.regNo = regNo;
		}

		public Integer getWardId() {
			return wardId;
		}

		public void setWardId(Integer wardId) {
			this.wardId = wardId;
		}

		public String getWardName() {
			return wardName;
		}

		public void setWardName(String wardName) {
			this.wardName = wardName;
		}

		public String getHealthId() {
			return healthId;
		}

		public void setHealthId(String healthId) {
			this.healthId = healthId;
		}

		public String getHealthIdNo() {
			return healthIdNo;
		}

		public void setHealthIdNo(String healthIdNo) {
			this.healthIdNo = healthIdNo;
		}

		public String getGender() {
			return gender;
		}

		public void setGender(String gender) {
			this.gender = gender;
		}

		public String getMobileNo() {
			return mobileNo;
		}

		public void setMobileNo(String mobileNo) {
			this.mobileNo = mobileNo;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getAdmDate() {
			return admDate;
		}

		public void setAdmDate(String admDate) {
			this.admDate = admDate;
		}

		public String getAge() {
			return age;
		}

		public void setAge(String age) {
			this.age = age;
		}

		public String getReleaseDate() {
			return releaseDate;
		}

		public void setReleaseDate(String releaseDate) {
			this.releaseDate = releaseDate;
		}
	    
	    
	    

}
