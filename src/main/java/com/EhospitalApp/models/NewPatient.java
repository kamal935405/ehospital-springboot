package com.EhospitalApp.models;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;


@Entity
@Table(name = "new_patient")
public class NewPatient {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "first_name", nullable = false) 
	    private String firstName;
	    
	    @Column(name = "middle_name")
	    private String middleName;
	    
	    @Column(name = "last_name") 
	    private String lastName;
	  
	    @Column(name = "date_of_birth", nullable = false)
	    private LocalDate dateOfBirth;

	    @Column(name = "gender", nullable = false)
	    private String gender;
	    
	    @Column(name = "mobile_no", nullable = false, unique = true)
	    private String mobileNo;
	    
	    @Column(name = "email")
	    private String email;
	    
	    @Column(name = "address", nullable = false)
	    private String address;
	    
	    @Column(name = "state", nullable = false)
	    private String state;
	    
	    @Column(name = "district", nullable = false)
	    private String district;
	    
	    @Column(name = "country", nullable = false)
	    private String country;
	    
	    @Column(name = "pincode", nullable = false)
	    private String pincode;
	    
	    @Column(name = "relation", nullable = false)
	    private String relation;
	    
	    @Column(name = "guardian", nullable = false)
	    private String guardian;
	    
	    @Column(name = "state_lgd_code", nullable = false)
	    private Integer stateLgdCode;
	    
	    @Column(name = "district_lgd_code", nullable = false)
	    private Integer districtLgdCode;
	    
	    @Column(name = "patient_age", length = 50)
	    private String patientAge;
	    
	    @Column(name = "fathers_name")
	    private String fathersName;
	    
	    @Column(name = "mothers_name")
	    private String motherName;
	    
	    @Column(name = "created_at")
	    private LocalDateTime createdAt;
	    
	    @PrePersist
	    protected void onCreate() {
	        this.createdAt = LocalDateTime.now();
	    }
	    
	    
	    
		public LocalDateTime getCreatedAt() {
			return createdAt;
		}



		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}



		public Long getId() {
			return id;
		}



		public void setId(Long id) {
			this.id = id;
		}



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



		public String getPatientAge() {
			return patientAge;
		}



		public void setPatientAge(String patientAge) {
			this.patientAge = patientAge;
		}



		public String getFathersName() {
			return fathersName;
		}



		public void setFathersName(String fathersName) {
			this.fathersName = fathersName;
		}



		public String getMotherName() {
			return motherName;
		}



		public void setMotherName(String motherName) {
			this.motherName = motherName;
		}



		public NewPatient(Long id, String firstName, String middleName, String lastName, LocalDate dateOfBirth,
				String gender, String mobileNo, String email, String address, String state, String district,
				String country, String pincode, String relation, String guardian, Integer stateLgdCode,
				Integer districtLgdCode, String patientAge, String fathersName, String motherName,
				LocalDateTime createdAt) {
			super();
			this.id = id;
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
			this.patientAge = patientAge;
			this.fathersName = fathersName;
			this.motherName = motherName;
			this.createdAt = createdAt;
		}



		public NewPatient() {
			super();
		}

    

}
