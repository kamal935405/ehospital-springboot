package com.EhospitalApp.models;

import java.math.BigDecimal;
import java.security.Timestamp;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;



@Entity
@Table(name = "tran_counter_receipt", schema = "billing")
@IdClass(TranCounterReceiptId.class)
public class TranCounterReceipt {
	
	
	@Id
    @Column(name = "receipt_no", nullable = false, precision = 18, scale = 0)
    private BigDecimal receiptNo;

    @Id
    @Column(name = "receipt_year", nullable = false)
    private Integer receiptYear;

    @Id
    @Column(name = "cash_book", nullable = false, length = 20)
    private String cashBook;

    @Column(name = "reg_no", nullable = false, length = 50)
    private String regNo;

    @Column(name = "ipd_admission_id", precision = 18, scale = 0)
    private BigDecimal ipdAdmissionId;

    @Column(name = "receipt_date")
    private Timestamp receiptDate;

    @Column(name = "gross")
    private Double gross;

    @Column(name = "discount")
    private Double discount;

    @Column(name = "discount_type", length = 10)
    private String discountType;

    @Column(name = "discount_note", length = 100)
    private String discountNote;

    @Column(name = "adv_pmt")
    private Double advPmt = 0.0;

    @Column(name = "refund")
    private Double refund = 0.0;

    @Column(name = "net")
    private Double net;

    @Column(name = "tot_refund_bill_amount")
    private Double totRefundBillAmount;

    @Column(name = "ent_date")
    private Timestamp entDate;

    @Column(name = "ent_by")
    private Integer entBy;

    @Column(name = "ent_from", length = 50)
    private String entFrom;

    @Column(name = "is_cancel", length = 1)
    private String isCancel;

    @Column(name = "bill_type", length = 20)
    private String billType;

    @Column(name = "adv_adjusted")
    private Double advAdjusted = 0.0;

    @Column(name = "credit_amount")
    private Double creditAmount;

    @Column(name = "credit_account_no", precision = 18, scale = 0)
    private BigDecimal creditAccountNo;

    @Column(name = "remarks", length = 150)
    private String remarks;

    @Column(name = "hospital_id")
    private Integer hospitalId;

    @Column(name = "patient_category", length = 10)
    private String patientCategory;

    @Column(name = "patient_name", length = 150)
    private String patientName;

    @Column(name = "pat_hospital_id")
    private Integer patHospitalId;

    @Column(name = "payement_mode", length = 20)
    private String payementMode;

    @Column(name = "payement_detail", length = 300)
    private String payementDetail;

    @Column(name = "patient_age", length = 50)
    private String patientAge;

    @Column(name = "patient_sex", length = 10)
    private String patientSex;

    @Column(name = "patient_address", columnDefinition = "text")
    private String patientAddress;

    @Column(name = "head_name", length = 100)
    private String headName;

    @Column(name = "other_details", length = 150)
    private String otherDetails;

    @Column(name = "manual_registered_other", length = 1)
    private Character manualRegisteredOther;

    @Column(name = "is_remitted")
    private Integer isRemitted = 0;

    @Column(name = "is_closed")
    private Integer isClosed = 0;

    @Column(name = "account_sattle_id")
    private Integer accountSattleId = 0;

    @Column(name = "counter_id")
    private Integer counterId = 0;

    @Column(name = "p_file_position", length = 100)
    private String pFilePosition;

    @Column(name = "monthly_income", length = 100)
    private String monthlyIncome;

    @Column(name = "head_of_account")
    private Integer headOfAccount = 1;

    @Column(name = "advance_offline")
    private Double advanceOffline = 0.0;

    @Column(name = "original_receiptno", length = 500)
    private String originalReceiptno;

    @Column(name = "file_no", length = 100)
    private String fileNo;

    @Column(name = "admission_date", length = 20)
    private String admissionDate;

    @Column(name = "ward_admitted", length = 100)
    private String wardAdmitted;

    @Column(name = "depositer_name", length = 150)
    private String depositerName;

    @Column(name = "billing_sub_categoty", length = 100)
    private String billingSubCategoty;

    @Column(name = "billing_sub_cat_detail", length = 100)
    private String billingSubCatDetail;

    @Column(name = "service_type", length = 50)
    private String serviceType;

    @Column(name = "cashcard_debit")
    private Double cashcardDebit = 0.0;

    @Column(name = "credit_refund")
    private Double creditRefund = 0.0;

    @Column(name = "credit_balance")
    private Double creditBalance = 0.0;

    @Column(name = "pmt_det", columnDefinition = "text")
    private String pmtDet;

    @Column(name = "fmt_pmt_det", columnDefinition = "text")
    private String fmtPmtDet;

    @Column(name = "dept_id")
    private Integer deptId = 0;

    @Column(name = "unit_id")
    private Integer unitId = 0;

    @Column(name = "dept_reg_no", precision = 15, scale = 0)
    private BigDecimal deptRegNo = BigDecimal.ZERO;

    @Column(name = "object_head_id")
    private Integer objectHeadId = 0;

    @Column(name = "object_head_code", length = 20)
    private String objectHeadCode;

    @Column(name = "minor_head_id")
    private Integer minorHeadId = 0;

    @Column(name = "minor_head_code", length = 20)
    private String minorHeadCode;

    @Column(name = "major_head_id")
    private Integer majorHeadId = 0;

    @Column(name = "major_head_code", length = 20)
    private String majorHeadCode;

    @Column(name = "plan_y_n", length = 2)
    private String planYN;

    @Column(name = "exemp_cat_details", length = 50)
    private String exempCatDetails;

    @Column(name = "exemp_type", length = 4)
    private String exempType;

    @Column(name = "exemp_id")
    private Integer exempId = 0;

    @Column(name = "exemp_amount")
    private Double exempAmount = 0.0;

    @Column(name = "centre_id")
    private Integer centreId = 0;

    @Column(name = "grant_receipt_no", length = 20)
    private String grantReceiptNo;

    @Column(name = "exemp_year")
    private Integer exempYear = 0;

    @Column(name = "online_tran_id", length = 100)
    private String onlineTranId;

    @Column(name = "online_receipt_no", precision = 18, scale = 0)
    private BigDecimal onlineReceiptNo;

    @Column(name = "online_tran_date")
    private LocalDateTime onlineTranDate;

    @Column(name = "is_online")
    private Integer isOnline = 0;

    @Column(name = "credit_acc_type", length = 20)
    private String creditAccType;

    @Column(name = "credit_tran_id", precision = 18, scale = 0)
    private BigDecimal creditTranId;

    @Column(name = "paytm_charge")
    private Double paytmCharge = 0.0;

    @Column(name = "payment_ref_no", length = 20)
    private String paymentRefNo;

    @Column(name = "payment_ref_remarks", length = 100)
    private String paymentRefRemarks;

    @Column(name = "adm_dept_id")
    private Integer admDeptId = 0;

    @Column(name = "adm_unit_id")
    private Integer admUnitId = 0;

    @Column(name = "adm_ward_id")
    private Integer admWardId = 0;

    @Column(name = "adm_bed_type")
    private Integer admBedType = 0;

    @Column(name = "adm_bed_no")
    private Integer admBedNo = 0;

    @Column(name = "balance_adjusted")
    private Double balanceAdjusted = 0.0;

    @Column(name = "ecard_tran_id")
    private Integer ecardTranId;

    @Column(name = "is_update_ecashcard")
    private Integer isUpdateEcashcard = 0;

    @Column(name = "selected_patient_category", length = 10)
    private String selectedPatientCategory;

    @Column(name = "gst_amount")
    private Double gstAmount = 0.0;

    @Column(name = "upi_tran_id", precision = 18, scale = 0)
    private BigDecimal upiTranId;

    @Column(name = "psprefno", length = 30)
    private String psprefno;

    @Column(name = "upitransrefno", length = 18)
    private String upitransrefno;

    @Column(name = "npcitransid", length = 35)
    private String npcitransid;

    @Column(name = "custrefno", precision = 12, scale = 0)
    private BigDecimal custrefno;

    //@Column(name = "service_consolidated_details", columnDefinition = "json")
    //private String serviceConsolidatedDetails;

    @Column(name = "is_receipt_synced")
    private Integer isReceiptSynced = 0;

	public BigDecimal getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(BigDecimal receiptNo) {
		this.receiptNo = receiptNo;
	}

	public Integer getReceiptYear() {
		return receiptYear;
	}

	public void setReceiptYear(Integer receiptYear) {
		this.receiptYear = receiptYear;
	}

	public String getCashBook() {
		return cashBook;
	}

	public void setCashBook(String cashBook) {
		this.cashBook = cashBook;
	}

	public String getRegNo() {
		return regNo;
	}

	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

	public BigDecimal getIpdAdmissionId() {
		return ipdAdmissionId;
	}

	public void setIpdAdmissionId(BigDecimal ipdAdmissionId) {
		this.ipdAdmissionId = ipdAdmissionId;
	}

	public Timestamp getReceiptDate() {
		return receiptDate;
	}

	public void setReceiptDate(Timestamp receiptDate) {
		this.receiptDate = receiptDate;
	}

	public Double getGross() {
		return gross;
	}

	public void setGross(Double gross) {
		this.gross = gross;
	}

	public Double getDiscount() {
		return discount;
	}

	public void setDiscount(Double discount) {
		this.discount = discount;
	}

	public String getDiscountType() {
		return discountType;
	}

	public void setDiscountType(String discountType) {
		this.discountType = discountType;
	}

	public String getDiscountNote() {
		return discountNote;
	}

	public void setDiscountNote(String discountNote) {
		this.discountNote = discountNote;
	}

	public Double getAdvPmt() {
		return advPmt;
	}

	public void setAdvPmt(Double advPmt) {
		this.advPmt = advPmt;
	}

	public Double getRefund() {
		return refund;
	}

	public void setRefund(Double refund) {
		this.refund = refund;
	}

	public Double getNet() {
		return net;
	}

	public void setNet(Double net) {
		this.net = net;
	}

	public Double getTotRefundBillAmount() {
		return totRefundBillAmount;
	}

	public void setTotRefundBillAmount(Double totRefundBillAmount) {
		this.totRefundBillAmount = totRefundBillAmount;
	}

	public Timestamp getEntDate() {
		return entDate;
	}

	public void setEntDate(Timestamp entDate) {
		this.entDate = entDate;
	}

	public Integer getEntBy() {
		return entBy;
	}

	public void setEntBy(Integer entBy) {
		this.entBy = entBy;
	}

	public String getEntFrom() {
		return entFrom;
	}

	public void setEntFrom(String entFrom) {
		this.entFrom = entFrom;
	}

	public String getIsCancel() {
		return isCancel;
	}

	public void setIsCancel(String isCancel) {
		this.isCancel = isCancel;
	}

	public String getBillType() {
		return billType;
	}

	public void setBillType(String billType) {
		this.billType = billType;
	}

	public Double getAdvAdjusted() {
		return advAdjusted;
	}

	public void setAdvAdjusted(Double advAdjusted) {
		this.advAdjusted = advAdjusted;
	}

	public Double getCreditAmount() {
		return creditAmount;
	}

	public void setCreditAmount(Double creditAmount) {
		this.creditAmount = creditAmount;
	}

	public BigDecimal getCreditAccountNo() {
		return creditAccountNo;
	}

	public void setCreditAccountNo(BigDecimal creditAccountNo) {
		this.creditAccountNo = creditAccountNo;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getPatientCategory() {
		return patientCategory;
	}

	public void setPatientCategory(String patientCategory) {
		this.patientCategory = patientCategory;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public Integer getPatHospitalId() {
		return patHospitalId;
	}

	public void setPatHospitalId(Integer patHospitalId) {
		this.patHospitalId = patHospitalId;
	}

	public String getPayementMode() {
		return payementMode;
	}

	public void setPayementMode(String payementMode) {
		this.payementMode = payementMode;
	}

	public String getPayementDetail() {
		return payementDetail;
	}

	public void setPayementDetail(String payementDetail) {
		this.payementDetail = payementDetail;
	}

	public String getPatientAge() {
		return patientAge;
	}

	public void setPatientAge(String patientAge) {
		this.patientAge = patientAge;
	}

	public String getPatientSex() {
		return patientSex;
	}

	public void setPatientSex(String patientSex) {
		this.patientSex = patientSex;
	}

	public String getPatientAddress() {
		return patientAddress;
	}

	public void setPatientAddress(String patientAddress) {
		this.patientAddress = patientAddress;
	}

	public String getHeadName() {
		return headName;
	}

	public void setHeadName(String headName) {
		this.headName = headName;
	}

	public String getOtherDetails() {
		return otherDetails;
	}

	public void setOtherDetails(String otherDetails) {
		this.otherDetails = otherDetails;
	}

	public Character getManualRegisteredOther() {
		return manualRegisteredOther;
	}

	public void setManualRegisteredOther(Character manualRegisteredOther) {
		this.manualRegisteredOther = manualRegisteredOther;
	}

	public Integer getIsRemitted() {
		return isRemitted;
	}

	public void setIsRemitted(Integer isRemitted) {
		this.isRemitted = isRemitted;
	}

	public Integer getIsClosed() {
		return isClosed;
	}

	public void setIsClosed(Integer isClosed) {
		this.isClosed = isClosed;
	}

	public Integer getAccountSattleId() {
		return accountSattleId;
	}

	public void setAccountSattleId(Integer accountSattleId) {
		this.accountSattleId = accountSattleId;
	}

	public Integer getCounterId() {
		return counterId;
	}

	public void setCounterId(Integer counterId) {
		this.counterId = counterId;
	}

	public String getpFilePosition() {
		return pFilePosition;
	}

	public void setpFilePosition(String pFilePosition) {
		this.pFilePosition = pFilePosition;
	}

	public String getMonthlyIncome() {
		return monthlyIncome;
	}

	public void setMonthlyIncome(String monthlyIncome) {
		this.monthlyIncome = monthlyIncome;
	}

	public Integer getHeadOfAccount() {
		return headOfAccount;
	}

	public void setHeadOfAccount(Integer headOfAccount) {
		this.headOfAccount = headOfAccount;
	}

	public Double getAdvanceOffline() {
		return advanceOffline;
	}

	public void setAdvanceOffline(Double advanceOffline) {
		this.advanceOffline = advanceOffline;
	}

	public String getOriginalReceiptno() {
		return originalReceiptno;
	}

	public void setOriginalReceiptno(String originalReceiptno) {
		this.originalReceiptno = originalReceiptno;
	}

	public String getFileNo() {
		return fileNo;
	}

	public void setFileNo(String fileNo) {
		this.fileNo = fileNo;
	}

	public String getAdmissionDate() {
		return admissionDate;
	}

	public void setAdmissionDate(String admissionDate) {
		this.admissionDate = admissionDate;
	}

	public String getWardAdmitted() {
		return wardAdmitted;
	}

	public void setWardAdmitted(String wardAdmitted) {
		this.wardAdmitted = wardAdmitted;
	}

	public String getDepositerName() {
		return depositerName;
	}

	public void setDepositerName(String depositerName) {
		this.depositerName = depositerName;
	}

	public String getBillingSubCategoty() {
		return billingSubCategoty;
	}

	public void setBillingSubCategoty(String billingSubCategoty) {
		this.billingSubCategoty = billingSubCategoty;
	}

	public String getBillingSubCatDetail() {
		return billingSubCatDetail;
	}

	public void setBillingSubCatDetail(String billingSubCatDetail) {
		this.billingSubCatDetail = billingSubCatDetail;
	}

	public String getServiceType() {
		return serviceType;
	}

	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	public Double getCashcardDebit() {
		return cashcardDebit;
	}

	public void setCashcardDebit(Double cashcardDebit) {
		this.cashcardDebit = cashcardDebit;
	}

	public Double getCreditRefund() {
		return creditRefund;
	}

	public void setCreditRefund(Double creditRefund) {
		this.creditRefund = creditRefund;
	}

	public Double getCreditBalance() {
		return creditBalance;
	}

	public void setCreditBalance(Double creditBalance) {
		this.creditBalance = creditBalance;
	}

	public String getPmtDet() {
		return pmtDet;
	}

	public void setPmtDet(String pmtDet) {
		this.pmtDet = pmtDet;
	}

	public String getFmtPmtDet() {
		return fmtPmtDet;
	}

	public void setFmtPmtDet(String fmtPmtDet) {
		this.fmtPmtDet = fmtPmtDet;
	}

	public Integer getDeptId() {
		return deptId;
	}

	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}

	public Integer getUnitId() {
		return unitId;
	}

	public void setUnitId(Integer unitId) {
		this.unitId = unitId;
	}

	public BigDecimal getDeptRegNo() {
		return deptRegNo;
	}

	public void setDeptRegNo(BigDecimal deptRegNo) {
		this.deptRegNo = deptRegNo;
	}

	public Integer getObjectHeadId() {
		return objectHeadId;
	}

	public void setObjectHeadId(Integer objectHeadId) {
		this.objectHeadId = objectHeadId;
	}

	public String getObjectHeadCode() {
		return objectHeadCode;
	}

	public void setObjectHeadCode(String objectHeadCode) {
		this.objectHeadCode = objectHeadCode;
	}

	public Integer getMinorHeadId() {
		return minorHeadId;
	}

	public void setMinorHeadId(Integer minorHeadId) {
		this.minorHeadId = minorHeadId;
	}

	public String getMinorHeadCode() {
		return minorHeadCode;
	}

	public void setMinorHeadCode(String minorHeadCode) {
		this.minorHeadCode = minorHeadCode;
	}

	public Integer getMajorHeadId() {
		return majorHeadId;
	}

	public void setMajorHeadId(Integer majorHeadId) {
		this.majorHeadId = majorHeadId;
	}

	public String getMajorHeadCode() {
		return majorHeadCode;
	}

	public void setMajorHeadCode(String majorHeadCode) {
		this.majorHeadCode = majorHeadCode;
	}

	public String getPlanYN() {
		return planYN;
	}

	public void setPlanYN(String planYN) {
		this.planYN = planYN;
	}

	public String getExempCatDetails() {
		return exempCatDetails;
	}

	public void setExempCatDetails(String exempCatDetails) {
		this.exempCatDetails = exempCatDetails;
	}

	public String getExempType() {
		return exempType;
	}

	public void setExempType(String exempType) {
		this.exempType = exempType;
	}

	public Integer getExempId() {
		return exempId;
	}

	public void setExempId(Integer exempId) {
		this.exempId = exempId;
	}

	public Double getExempAmount() {
		return exempAmount;
	}

	public void setExempAmount(Double exempAmount) {
		this.exempAmount = exempAmount;
	}

	public Integer getCentreId() {
		return centreId;
	}

	public void setCentreId(Integer centreId) {
		this.centreId = centreId;
	}

	public String getGrantReceiptNo() {
		return grantReceiptNo;
	}

	public void setGrantReceiptNo(String grantReceiptNo) {
		this.grantReceiptNo = grantReceiptNo;
	}

	public Integer getExempYear() {
		return exempYear;
	}

	public void setExempYear(Integer exempYear) {
		this.exempYear = exempYear;
	}

	public String getOnlineTranId() {
		return onlineTranId;
	}

	public void setOnlineTranId(String onlineTranId) {
		this.onlineTranId = onlineTranId;
	}

	public BigDecimal getOnlineReceiptNo() {
		return onlineReceiptNo;
	}

	public void setOnlineReceiptNo(BigDecimal onlineReceiptNo) {
		this.onlineReceiptNo = onlineReceiptNo;
	}

	public LocalDateTime getOnlineTranDate() {
		return onlineTranDate;
	}

	public void setOnlineTranDate(LocalDateTime onlineTranDate) {
		this.onlineTranDate = onlineTranDate;
	}

	public Integer getIsOnline() {
		return isOnline;
	}

	public void setIsOnline(Integer isOnline) {
		this.isOnline = isOnline;
	}

	public String getCreditAccType() {
		return creditAccType;
	}

	public void setCreditAccType(String creditAccType) {
		this.creditAccType = creditAccType;
	}

	public BigDecimal getCreditTranId() {
		return creditTranId;
	}

	public void setCreditTranId(BigDecimal creditTranId) {
		this.creditTranId = creditTranId;
	}

	public Double getPaytmCharge() {
		return paytmCharge;
	}

	public void setPaytmCharge(Double paytmCharge) {
		this.paytmCharge = paytmCharge;
	}

	public String getPaymentRefNo() {
		return paymentRefNo;
	}

	public void setPaymentRefNo(String paymentRefNo) {
		this.paymentRefNo = paymentRefNo;
	}

	public String getPaymentRefRemarks() {
		return paymentRefRemarks;
	}

	public void setPaymentRefRemarks(String paymentRefRemarks) {
		this.paymentRefRemarks = paymentRefRemarks;
	}

	public Integer getAdmDeptId() {
		return admDeptId;
	}

	public void setAdmDeptId(Integer admDeptId) {
		this.admDeptId = admDeptId;
	}

	public Integer getAdmUnitId() {
		return admUnitId;
	}

	public void setAdmUnitId(Integer admUnitId) {
		this.admUnitId = admUnitId;
	}

	public Integer getAdmWardId() {
		return admWardId;
	}

	public void setAdmWardId(Integer admWardId) {
		this.admWardId = admWardId;
	}

	public Integer getAdmBedType() {
		return admBedType;
	}

	public void setAdmBedType(Integer admBedType) {
		this.admBedType = admBedType;
	}

	public Integer getAdmBedNo() {
		return admBedNo;
	}

	public void setAdmBedNo(Integer admBedNo) {
		this.admBedNo = admBedNo;
	}

	public Double getBalanceAdjusted() {
		return balanceAdjusted;
	}

	public void setBalanceAdjusted(Double balanceAdjusted) {
		this.balanceAdjusted = balanceAdjusted;
	}

	public Integer getEcardTranId() {
		return ecardTranId;
	}

	public void setEcardTranId(Integer ecardTranId) {
		this.ecardTranId = ecardTranId;
	}

	public Integer getIsUpdateEcashcard() {
		return isUpdateEcashcard;
	}

	public void setIsUpdateEcashcard(Integer isUpdateEcashcard) {
		this.isUpdateEcashcard = isUpdateEcashcard;
	}

	public String getSelectedPatientCategory() {
		return selectedPatientCategory;
	}

	public void setSelectedPatientCategory(String selectedPatientCategory) {
		this.selectedPatientCategory = selectedPatientCategory;
	}

	public Double getGstAmount() {
		return gstAmount;
	}

	public void setGstAmount(Double gstAmount) {
		this.gstAmount = gstAmount;
	}

	public BigDecimal getUpiTranId() {
		return upiTranId;
	}

	public void setUpiTranId(BigDecimal upiTranId) {
		this.upiTranId = upiTranId;
	}

	public String getPsprefno() {
		return psprefno;
	}

	public void setPsprefno(String psprefno) {
		this.psprefno = psprefno;
	}

	public String getUpitransrefno() {
		return upitransrefno;
	}

	public void setUpitransrefno(String upitransrefno) {
		this.upitransrefno = upitransrefno;
	}

	public String getNpcitransid() {
		return npcitransid;
	}

	public void setNpcitransid(String npcitransid) {
		this.npcitransid = npcitransid;
	}

	public BigDecimal getCustrefno() {
		return custrefno;
	}

	public void setCustrefno(BigDecimal custrefno) {
		this.custrefno = custrefno;
	}

	

	public Integer getIsReceiptSynced() {
		return isReceiptSynced;
	}

	public void setIsReceiptSynced(Integer isReceiptSynced) {
		this.isReceiptSynced = isReceiptSynced;
	}

	public TranCounterReceipt() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TranCounterReceipt(BigDecimal receiptNo, Integer receiptYear, String cashBook, String regNo,
			BigDecimal ipdAdmissionId, Timestamp receiptDate, Double gross, Double discount, String discountType,
			String discountNote, Double advPmt, Double refund, Double net, Double totRefundBillAmount,
			Timestamp entDate, Integer entBy, String entFrom, String isCancel, String billType, Double advAdjusted,
			Double creditAmount, BigDecimal creditAccountNo, String remarks, Integer hospitalId, String patientCategory,
			String patientName, Integer patHospitalId, String payementMode, String payementDetail, String patientAge,
			String patientSex, String patientAddress, String headName, String otherDetails,
			Character manualRegisteredOther, Integer isRemitted, Integer isClosed, Integer accountSattleId,
			Integer counterId, String pFilePosition, String monthlyIncome, Integer headOfAccount, Double advanceOffline,
			String originalReceiptno, String fileNo, String admissionDate, String wardAdmitted, String depositerName,
			String billingSubCategoty, String billingSubCatDetail, String serviceType, Double cashcardDebit,
			Double creditRefund, Double creditBalance, String pmtDet, String fmtPmtDet, Integer deptId, Integer unitId,
			BigDecimal deptRegNo, Integer objectHeadId, String objectHeadCode, Integer minorHeadId,
			String minorHeadCode, Integer majorHeadId, String majorHeadCode, String planYN, String exempCatDetails,
			String exempType, Integer exempId, Double exempAmount, Integer centreId, String grantReceiptNo,
			Integer exempYear, String onlineTranId, BigDecimal onlineReceiptNo, LocalDateTime onlineTranDate,
			Integer isOnline, String creditAccType, BigDecimal creditTranId, Double paytmCharge, String paymentRefNo,
			String paymentRefRemarks, Integer admDeptId, Integer admUnitId, Integer admWardId, Integer admBedType,
			Integer admBedNo, Double balanceAdjusted, Integer ecardTranId, Integer isUpdateEcashcard,
			String selectedPatientCategory, Double gstAmount, BigDecimal upiTranId, String psprefno,
			String upitransrefno, String npcitransid, BigDecimal custrefno, String serviceConsolidatedDetails,
			Integer isReceiptSynced) {
		super();
		this.receiptNo = receiptNo;
		this.receiptYear = receiptYear;
		this.cashBook = cashBook;
		this.regNo = regNo;
		this.ipdAdmissionId = ipdAdmissionId;
		this.receiptDate = receiptDate;
		this.gross = gross;
		this.discount = discount;
		this.discountType = discountType;
		this.discountNote = discountNote;
		this.advPmt = advPmt;
		this.refund = refund;
		this.net = net;
		this.totRefundBillAmount = totRefundBillAmount;
		this.entDate = entDate;
		this.entBy = entBy;
		this.entFrom = entFrom;
		this.isCancel = isCancel;
		this.billType = billType;
		this.advAdjusted = advAdjusted;
		this.creditAmount = creditAmount;
		this.creditAccountNo = creditAccountNo;
		this.remarks = remarks;
		this.hospitalId = hospitalId;
		this.patientCategory = patientCategory;
		this.patientName = patientName;
		this.patHospitalId = patHospitalId;
		this.payementMode = payementMode;
		this.payementDetail = payementDetail;
		this.patientAge = patientAge;
		this.patientSex = patientSex;
		this.patientAddress = patientAddress;
		this.headName = headName;
		this.otherDetails = otherDetails;
		this.manualRegisteredOther = manualRegisteredOther;
		this.isRemitted = isRemitted;
		this.isClosed = isClosed;
		this.accountSattleId = accountSattleId;
		this.counterId = counterId;
		this.pFilePosition = pFilePosition;
		this.monthlyIncome = monthlyIncome;
		this.headOfAccount = headOfAccount;
		this.advanceOffline = advanceOffline;
		this.originalReceiptno = originalReceiptno;
		this.fileNo = fileNo;
		this.admissionDate = admissionDate;
		this.wardAdmitted = wardAdmitted;
		this.depositerName = depositerName;
		this.billingSubCategoty = billingSubCategoty;
		this.billingSubCatDetail = billingSubCatDetail;
		this.serviceType = serviceType;
		this.cashcardDebit = cashcardDebit;
		this.creditRefund = creditRefund;
		this.creditBalance = creditBalance;
		this.pmtDet = pmtDet;
		this.fmtPmtDet = fmtPmtDet;
		this.deptId = deptId;
		this.unitId = unitId;
		this.deptRegNo = deptRegNo;
		this.objectHeadId = objectHeadId;
		this.objectHeadCode = objectHeadCode;
		this.minorHeadId = minorHeadId;
		this.minorHeadCode = minorHeadCode;
		this.majorHeadId = majorHeadId;
		this.majorHeadCode = majorHeadCode;
		this.planYN = planYN;
		this.exempCatDetails = exempCatDetails;
		this.exempType = exempType;
		this.exempId = exempId;
		this.exempAmount = exempAmount;
		this.centreId = centreId;
		this.grantReceiptNo = grantReceiptNo;
		this.exempYear = exempYear;
		this.onlineTranId = onlineTranId;
		this.onlineReceiptNo = onlineReceiptNo;
		this.onlineTranDate = onlineTranDate;
		this.isOnline = isOnline;
		this.creditAccType = creditAccType;
		this.creditTranId = creditTranId;
		this.paytmCharge = paytmCharge;
		this.paymentRefNo = paymentRefNo;
		this.paymentRefRemarks = paymentRefRemarks;
		this.admDeptId = admDeptId;
		this.admUnitId = admUnitId;
		this.admWardId = admWardId;
		this.admBedType = admBedType;
		this.admBedNo = admBedNo;
		this.balanceAdjusted = balanceAdjusted;
		this.ecardTranId = ecardTranId;
		this.isUpdateEcashcard = isUpdateEcashcard;
		this.selectedPatientCategory = selectedPatientCategory;
		this.gstAmount = gstAmount;
		this.upiTranId = upiTranId;
		this.psprefno = psprefno;
		this.upitransrefno = upitransrefno;
		this.npcitransid = npcitransid;
		this.custrefno = custrefno;
		
		this.isReceiptSynced = isReceiptSynced;
	}
    
    
    

}
