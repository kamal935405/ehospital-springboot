package com.EhospitalApp.dto;

import java.time.LocalDate;

public class NewPatientDTO {
	
	    private String firstName;
	    
	    private String middleName;
	    
	    private String lastName;
	  
	    private LocalDate dateOfBirth;
	    
	    private String gender;
	    
	    private String mobileNo;
	    
	    private String email;
	    
	    private String address;
	    
	    private String state;
	    
	    private String district;
	    
	    private String country;
	    
	    private String pincode;
	    
	    private String relation;
	    
	    private String guardian;
	    
	    private Integer stateLgdCode;
	    
	    private Integer districtLgdCode;
	    
		/*
		 * private String fathersName;
		 * 
		 * private String motherName;
		 */

		public String getFirstName() {
			return firstName;
		}

		public void setFirstName(String firstName) {
			this.firstName = firstName;
		}

		public String getMiddleName() {
			return middleName;
		}

		public void setMiddleName(String middleName) {
			this.middleName = middleName;
		}

		public String getLastName() {
			return lastName;
		}

		public void setLastName(String lastName) {
			this.lastName = lastName;
		}

		public LocalDate getDateOfBirth() {
			return dateOfBirth;
		}

		public void setDateOfBirth(LocalDate dateOfBirth) {
			this.dateOfBirth = dateOfBirth;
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

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public String getState() {
			return state;
		}

		public void setState(String state) {
			this.state = state;
		}

		public String getDistrict() {
			return district;
		}

		public void setDistrict(String district) {
			this.district = district;
		}

		public String getCountry() {
			return country;
		}

		public void setCountry(String country) {
			this.country = country;
		}

		public String getPincode() {
			return pincode;
		}

		public void setPincode(String pincode) {
			this.pincode = pincode;
		}

		public String getRelation() {
			return relation;
		}

		public void setRelation(String relation) {
			this.relation = relation;
		}

		public String getGuardian() {
			return guardian;
		}

		public void setGuardian(String guardian) {
			this.guardian = guardian;
		}

		public Integer getStateLgdCode() {
			return stateLgdCode;
		}

		public void setStateLgdCode(Integer stateLgdCode) {
			this.stateLgdCode = stateLgdCode;
		}

		public Integer getDistrictLgdCode() {
			return districtLgdCode;
		}

		public void setDistrictLgdCode(Integer districtLgdCode) {
			this.districtLgdCode = districtLgdCode;
		}

		/*
		 * public String getFathersName() { return fathersName; }
		 * 
		 * public void setFathersName(String fathersName) { this.fathersName =
		 * fathersName; }
		 * 
		 * public String getMotherName() { return motherName; }
		 * 
		 * public void setMotherName(String motherName) { this.motherName = motherName;
		 * }
		 */

		public NewPatientDTO(String firstName, String middleName, String lastName, LocalDate dateOfBirth, String gender,
				String mobileNo, String email, String address, String state, String district, String country,
				String pincode, String relation, String guardian, Integer stateLgdCode, Integer districtLgdCode
				) {
			super();
			this.firstName = firstName;
			this.middleName = middleName;
			this.lastName = lastName;
			this.dateOfBirth = dateOfBirth;
			this.gender = gender;
			this.mobileNo = mobileNo;
			this.email = email;
			this.address = address;
			this.state = state;
			this.district = district;
			this.country = country;
			this.pincode = pincode;
			this.relation = relation;
			this.guardian = guardian;
			this.stateLgdCode = stateLgdCode;
			this.districtLgdCode = districtLgdCode;
			/*
			 * this.fathersName = fathersName; this.motherName = motherName;
			 */
		}

		public NewPatientDTO() {
			super();
		}
	    
	    
	    




}
