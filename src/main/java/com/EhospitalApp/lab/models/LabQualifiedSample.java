package com.EhospitalApp.lab.models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "lab_qualified_sample", schema = "laboratory")
public class LabQualifiedSample {

	
	
	    @Id
	    @Column(name = "sample_quality_slno", nullable = false, precision = 19, scale = 0)
	    private BigDecimal sampleQualitySlno;

	  
	    @Column(name = "sample_quality_sl_year", nullable = false)
	    private Integer sampleQualitySlYear;

	   
	    @Column(name = "hospital_id", nullable = false)
	    private Integer hospitalId;

	    @Column(name = "sample_no", precision = 19, scale = 0)
	    private BigDecimal sampleNo;

	    @Column(name = "sample_year")
	    private Integer sampleYear;

	    @Column(name = "daily_sampleno_str", length = 50)
	    private String dailySamplenoStr;

	    @Column(name = "status", length = 10)
	    private String status;

	    @Column(name = "status_details")
	    private String statusDetails;

	    @Column(name = "lab_id")
	    private Integer labId;

	    @Column(name = "lab_name", length = 100)
	    private String labName;

	    @Column(name = "lab_centre_id")
	    private Integer labCentreId;

	    @Column(name = "entry_time")
	    private OffsetDateTime entryTime;

	    @Column(name = "entry_user", length = 50)
	    private String entryUser;

	    @Column(name = "entry_machine", length = 50)
	    private String entryMachine;

	    @Column(name = "sample_comment")
	    private String sampleComment;

	    @Column(name = "requi_id")
	    private String requiId;

	    @Column(name = "requi_year")
	    private String requiYear;

	    @Column(name = "requi_date")
	    private String requiDate;

	    @Column(name = "order_by")
	    private String orderBy;

	    @Column(name = "order_by_name")
	    private String orderByName;

	    @Column(name = "reg_no", length = 50)
	    private String regNo;

	    @Column(name = "patient_id", precision = 19, scale = 0)
	    private BigDecimal patientId;

	    @Column(name = "patient_name", length = 200)
	    private String patientName;

	    @Column(name = "p_address", length = 200)
	    private String pAddress;

	    @Column(name = "sex", length = 20)
	    private String sex;

	    @Column(name = "reg_date")
	    private OffsetDateTime regDate;

	    @Column(name = "p_age", length = 100)
	    private String pAge;

	    @Column(name = "ipd_admission_id", precision = 18, scale = 0)
	    private BigDecimal ipdAdmissionId;

	    @Column(name = "p_file_position", length = 100)
	    private String pFilePosition;

	    @Column(name = "mrd_no", precision = 10, scale = 0)
	    private BigDecimal mrdNo;

	    @Column(name = "dept_id")
	    private Integer deptId;

	    @Column(name = "dept_name", length = 100)
	    private String deptName;

	    @Column(name = "ward_id")
	    private Integer wardId;

	    @Column(name = "ward_name", length = 70)
	    private String wardName;

	    @Column(name = "unit_id")
	    private Integer unitId;

	    @Column(name = "unit_name", length = 40)
	    private String unitName;

	    @Column(name = "unit_incharge", length = 254)
	    private String unitIncharge;

	    @Column(name = "bed_no", length = 25)
	    private String bedNo;

	    @Column(name = "collection_centre_id")
	    private Short collectionCentreId;

	    @Column(name = "collection_centre_name", length = 100)
	    private String collectionCentreName;

	    @Column(name = "collection_date_time")
	    private OffsetDateTime collectionDateTime;

	    @Column(name = "lab_reference_no", length = 50)
	    private String labReferenceNo;

	    @Column(name = "requi_comments")
	    private String requiComments;

	    @Column(name = "priority")
	    private String priority;

	    @Column(name = "test_subtest_details")
	    private String testSubtestDetails;

	    @Column(name = "hl7msg_gen")
	    private Short hl7msgGen;

	    @Column(name = "p_dob")
	    private LocalDate pDob;

	    @Column(name = "is_verified")
	    private Integer isVerified;

	    @Column(name = "verified_date_time")
	    private OffsetDateTime verifiedDateTime;

	    @Column(name = "overall_comment")
	    private String overallComment;

	    @Column(name = "verified_obs_details")
	    private String verifiedObsDetails;

	    @Column(name = "cash_book")
	    private String cashBook;

	    @Column(name = "amount")
	    private String amount;

	    @Column(name = "bill_date")
	    private String billDate;

	    @Column(name = "receipt_no")
	    private String receiptNo;

	    @Column(name = "receipt_year")
	    private String receiptYear;

	    @Column(name = "p_contactdetails", length = 150)
	    private String pContactDetails;

	    @Column(name = "p_initial", length = 10)
	    private String pInitial;

	    @Column(name = "p_fname", length = 30)
	    private String pFname;

	    @Column(name = "p_mname", length = 30)
	    private String pMname;

	    @Column(name = "p_lname", length = 30)
	    private String pLname;

	    @Column(name = "is_auto_verify")
	    private Integer isAutoVerify;

	    @Column(name = "is_shared")
	    private Integer isShared;

	    @Column(name = "srf_id")
	    private String srfId;

	    @Column(name = "guardian_name")
	    private String guardianName;

		public BigDecimal getSampleQualitySlno() {
			return sampleQualitySlno;
		}

		public void setSampleQualitySlno(BigDecimal sampleQualitySlno) {
			this.sampleQualitySlno = sampleQualitySlno;
		}

		public Integer getSampleQualitySlYear() {
			return sampleQualitySlYear;
		}

		public void setSampleQualitySlYear(Integer sampleQualitySlYear) {
			this.sampleQualitySlYear = sampleQualitySlYear;
		}

		public Integer getHospitalId() {
			return hospitalId;
		}

		public void setHospitalId(Integer hospitalId) {
			this.hospitalId = hospitalId;
		}

	

		public BigDecimal getSampleNo() {
			return sampleNo;
		}

		public void setSampleNo(BigDecimal sampleNo) {
			this.sampleNo = sampleNo;
		}

		public Integer getSampleYear() {
			return sampleYear;
		}

		public void setSampleYear(Integer sampleYear) {
			this.sampleYear = sampleYear;
		}

		public String getDailySamplenoStr() {
			return dailySamplenoStr;
		}

		public void setDailySamplenoStr(String dailySamplenoStr) {
			this.dailySamplenoStr = dailySamplenoStr;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public String getStatusDetails() {
			return statusDetails;
		}

		public void setStatusDetails(String statusDetails) {
			this.statusDetails = statusDetails;
		}

		public Integer getLabId() {
			return labId;
		}

		public void setLabId(Integer labId) {
			this.labId = labId;
		}

		public String getLabName() {
			return labName;
		}

		public void setLabName(String labName) {
			this.labName = labName;
		}

		public Integer getLabCentreId() {
			return labCentreId;
		}

		public void setLabCentreId(Integer labCentreId) {
			this.labCentreId = labCentreId;
		}

		public OffsetDateTime getEntryTime() {
			return entryTime;
		}

		public void setEntryTime(OffsetDateTime entryTime) {
			this.entryTime = entryTime;
		}

		public String getEntryUser() {
			return entryUser;
		}

		public void setEntryUser(String entryUser) {
			this.entryUser = entryUser;
		}

		public String getEntryMachine() {
			return entryMachine;
		}

		public void setEntryMachine(String entryMachine) {
			this.entryMachine = entryMachine;
		}

		public String getSampleComment() {
			return sampleComment;
		}

		public void setSampleComment(String sampleComment) {
			this.sampleComment = sampleComment;
		}

		public String getRequiId() {
			return requiId;
		}

		public void setRequiId(String requiId) {
			this.requiId = requiId;
		}

		public String getRequiYear() {
			return requiYear;
		}

		public void setRequiYear(String requiYear) {
			this.requiYear = requiYear;
		}

		public String getRequiDate() {
			return requiDate;
		}

		public void setRequiDate(String requiDate) {
			this.requiDate = requiDate;
		}

		public String getOrderBy() {
			return orderBy;
		}

		public void setOrderBy(String orderBy) {
			this.orderBy = orderBy;
		}

		public String getOrderByName() {
			return orderByName;
		}

		public void setOrderByName(String orderByName) {
			this.orderByName = orderByName;
		}

		public String getRegNo() {
			return regNo;
		}

		public void setRegNo(String regNo) {
			this.regNo = regNo;
		}

		public BigDecimal getPatientId() {
			return patientId;
		}

		public void setPatientId(BigDecimal patientId) {
			this.patientId = patientId;
		}

		public String getPatientName() {
			return patientName;
		}

		public void setPatientName(String patientName) {
			this.patientName = patientName;
		}

		public String getpAddress() {
			return pAddress;
		}

		public void setpAddress(String pAddress) {
			this.pAddress = pAddress;
		}

		public String getSex() {
			return sex;
		}

		public void setSex(String sex) {
			this.sex = sex;
		}

		public OffsetDateTime getRegDate() {
			return regDate;
		}

		public void setRegDate(OffsetDateTime regDate) {
			this.regDate = regDate;
		}

		public String getpAge() {
			return pAge;
		}

		public void setpAge(String pAge) {
			this.pAge = pAge;
		}

		public BigDecimal getIpdAdmissionId() {
			return ipdAdmissionId;
		}

		public void setIpdAdmissionId(BigDecimal ipdAdmissionId) {
			this.ipdAdmissionId = ipdAdmissionId;
		}

		public String getpFilePosition() {
			return pFilePosition;
		}

		public void setpFilePosition(String pFilePosition) {
			this.pFilePosition = pFilePosition;
		}

		public BigDecimal getMrdNo() {
			return mrdNo;
		}

		public void setMrdNo(BigDecimal mrdNo) {
			this.mrdNo = mrdNo;
		}

		public Integer getDeptId() {
			return deptId;
		}

		public void setDeptId(Integer deptId) {
			this.deptId = deptId;
		}

		public String getDeptName() {
			return deptName;
		}

		public void setDeptName(String deptName) {
			this.deptName = deptName;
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

		public Integer getUnitId() {
			return unitId;
		}

		public void setUnitId(Integer unitId) {
			this.unitId = unitId;
		}

		public String getUnitName() {
			return unitName;
		}

		public void setUnitName(String unitName) {
			this.unitName = unitName;
		}

		public String getUnitIncharge() {
			return unitIncharge;
		}

		public void setUnitIncharge(String unitIncharge) {
			this.unitIncharge = unitIncharge;
		}

		public String getBedNo() {
			return bedNo;
		}

		public void setBedNo(String bedNo) {
			this.bedNo = bedNo;
		}

		public Short getCollectionCentreId() {
			return collectionCentreId;
		}

		public void setCollectionCentreId(Short collectionCentreId) {
			this.collectionCentreId = collectionCentreId;
		}

		public String getCollectionCentreName() {
			return collectionCentreName;
		}

		public void setCollectionCentreName(String collectionCentreName) {
			this.collectionCentreName = collectionCentreName;
		}

		public OffsetDateTime getCollectionDateTime() {
			return collectionDateTime;
		}

		public void setCollectionDateTime(OffsetDateTime collectionDateTime) {
			this.collectionDateTime = collectionDateTime;
		}

		public String getLabReferenceNo() {
			return labReferenceNo;
		}

		public void setLabReferenceNo(String labReferenceNo) {
			this.labReferenceNo = labReferenceNo;
		}

		public String getRequiComments() {
			return requiComments;
		}

		public void setRequiComments(String requiComments) {
			this.requiComments = requiComments;
		}

		public String getPriority() {
			return priority;
		}

		public void setPriority(String priority) {
			this.priority = priority;
		}

		public String getTestSubtestDetails() {
			return testSubtestDetails;
		}

		public void setTestSubtestDetails(String testSubtestDetails) {
			this.testSubtestDetails = testSubtestDetails;
		}

		public Short getHl7msgGen() {
			return hl7msgGen;
		}

		public void setHl7msgGen(Short hl7msgGen) {
			this.hl7msgGen = hl7msgGen;
		}

		public LocalDate getpDob() {
			return pDob;
		}

		public void setpDob(LocalDate pDob) {
			this.pDob = pDob;
		}

		public Integer getIsVerified() {
			return isVerified;
		}

		public void setIsVerified(Integer isVerified) {
			this.isVerified = isVerified;
		}

		public OffsetDateTime getVerifiedDateTime() {
			return verifiedDateTime;
		}

		public void setVerifiedDateTime(OffsetDateTime verifiedDateTime) {
			this.verifiedDateTime = verifiedDateTime;
		}

		public String getOverallComment() {
			return overallComment;
		}

		public void setOverallComment(String overallComment) {
			this.overallComment = overallComment;
		}

		public String getVerifiedObsDetails() {
			return verifiedObsDetails;
		}

		public void setVerifiedObsDetails(String verifiedObsDetails) {
			this.verifiedObsDetails = verifiedObsDetails;
		}

		public String getCashBook() {
			return cashBook;
		}

		public void setCashBook(String cashBook) {
			this.cashBook = cashBook;
		}

		public String getAmount() {
			return amount;
		}

		public void setAmount(String amount) {
			this.amount = amount;
		}

		public String getBillDate() {
			return billDate;
		}

		public void setBillDate(String billDate) {
			this.billDate = billDate;
		}

		public String getReceiptNo() {
			return receiptNo;
		}

		public void setReceiptNo(String receiptNo) {
			this.receiptNo = receiptNo;
		}

		public String getReceiptYear() {
			return receiptYear;
		}

		public void setReceiptYear(String receiptYear) {
			this.receiptYear = receiptYear;
		}

		public String getpContactDetails() {
			return pContactDetails;
		}

		public void setpContactDetails(String pContactDetails) {
			this.pContactDetails = pContactDetails;
		}

		public String getpInitial() {
			return pInitial;
		}

		public void setpInitial(String pInitial) {
			this.pInitial = pInitial;
		}

		public String getpFname() {
			return pFname;
		}

		public void setpFname(String pFname) {
			this.pFname = pFname;
		}

		public String getpMname() {
			return pMname;
		}

		public void setpMname(String pMname) {
			this.pMname = pMname;
		}

		public String getpLname() {
			return pLname;
		}

		public void setpLname(String pLname) {
			this.pLname = pLname;
		}

		public Integer getIsAutoVerify() {
			return isAutoVerify;
		}

		public void setIsAutoVerify(Integer isAutoVerify) {
			this.isAutoVerify = isAutoVerify;
		}

		public Integer getIsShared() {
			return isShared;
		}

		public void setIsShared(Integer isShared) {
			this.isShared = isShared;
		}

		public String getSrfId() {
			return srfId;
		}

		public void setSrfId(String srfId) {
			this.srfId = srfId;
		}

		public String getGuardianName() {
			return guardianName;
		}

		public void setGuardianName(String guardianName) {
			this.guardianName = guardianName;
		}
	    
	    
}
