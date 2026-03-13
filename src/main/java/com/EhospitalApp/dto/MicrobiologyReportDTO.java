package com.EhospitalApp.dto;

public class MicrobiologyReportDTO {

	private String regNo;
	private String pname;
	private Integer age;
	private String psex;
	private String contactDetails;
	private String templateUsed;
	private String subTestName;
	private Integer testId;
	private Integer subTestId;
	private String sampleCollectionDateTime;
	private String sampleCollectionDateOnly;
	private String verifyDateTime;
	private String enteredBy;
	private String verifiedBy;

	public String getRegNo() {
		return regNo;
	}

	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getPsex() {
		return psex;
	}

	public void setPsex(String psex) {
		this.psex = psex;
	}

	public String getContactDetails() {
		return contactDetails;
	}

	public void setContactDetails(String contactDetails) {
		this.contactDetails = contactDetails;
	}

	public String getTemplateUsed() {
		return templateUsed;
	}

	public void setTemplateUsed(String templateUsed) {
		this.templateUsed = templateUsed;
	}

	public String getSubTestName() {
		return subTestName;
	}

	public void setSubTestName(String subTestName) {
		this.subTestName = subTestName;
	}

	public Integer getTestId() {
		return testId;
	}

	public void setTestId(Integer testId) {
		this.testId = testId;
	}

	public Integer getSubTestId() {
		return subTestId;
	}

	public void setSubTestId(Integer subTestId) {
		this.subTestId = subTestId;
	}

	public String getSampleCollectionDateTime() {
		return sampleCollectionDateTime;
	}

	public void setSampleCollectionDateTime(String sampleCollectionDateTime) {
		this.sampleCollectionDateTime = sampleCollectionDateTime;
	}

	public String getSampleCollectionDateOnly() {
		return sampleCollectionDateOnly;
	}

	public void setSampleCollectionDateOnly(String sampleCollectionDateOnly) {
		this.sampleCollectionDateOnly = sampleCollectionDateOnly;
	}

	public String getVerifyDateTime() {
		return verifyDateTime;
	}

	public void setVerifyDateTime(String verifyDateTime) {
		this.verifyDateTime = verifyDateTime;
	}

	public String getEnteredBy() {
		return enteredBy;
	}

	public void setEnteredBy(String enteredBy) {
		this.enteredBy = enteredBy;
	}

	public String getVerifiedBy() {
		return verifiedBy;
	}

	public void setVerifiedBy(String verifiedBy) {
		this.verifiedBy = verifiedBy;
	}

	public MicrobiologyReportDTO() {
		
	}

	public MicrobiologyReportDTO(
	        String regNo,
	        String pname,
	        Integer age,
	        String psex,
	        String contactDetails,
	        String templateUsed,
	        String subTestName,
	        Integer testId,
	        Integer subTestId,
	        String sampleCollectionDateTime,
	        String sampleCollectionDateOnly,
	        String verifyDateTime,
	        String enteredBy,
	        String verifiedBy
	    ) {
	        this.regNo = regNo;
	        this.pname = pname;
	        this.age = age;
	        this.psex = psex;
	        this.contactDetails = contactDetails;
	        this.templateUsed = templateUsed;
	        this.subTestName = subTestName;
	        this.testId = testId;
	        this.subTestId = subTestId;
	        this.sampleCollectionDateTime = sampleCollectionDateTime;
	        this.sampleCollectionDateOnly = sampleCollectionDateOnly;
	        this.verifyDateTime = verifyDateTime;
	        this.enteredBy = enteredBy;
	        this.verifiedBy = verifiedBy;
	    }
}
