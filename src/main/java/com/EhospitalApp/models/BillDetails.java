package com.EhospitalApp.models;


import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.ZonedDateTime;

@Entity
@Table(name = "tran_bill_details", schema = "billing")
@IdClass(BillDetailsId.class)
public class BillDetails {
    
    @Id
    @Column(name = "bill_no", precision = 10, scale = 0)
    private BigDecimal billNo;
    
    @Id
    @Column(name = "bill_year")
    private Integer billYear;
    
    @Id
    @Column(name = "test_id")
    private Integer testId;
    
    @Id
    @Column(name = "sub_test_id")
    private Integer subTestId;
    
    @Column(name = "qtn")
    private Double quantity;
    
    @Column(name = "charge_per_subtest")
    private Double chargePerSubtest;
    
    @Column(name = "gross")
    private Double gross;
    
    @Column(name = "discount_per")
    private Double discountPercentage;
    
    @Column(name = "discount_amount")
    private Double discountAmount;
    
    @Column(name = "net")
    private Double net;
    
    @Column(name = "receipt_no", precision = 10, scale = 0)
    private BigDecimal receiptNo = BigDecimal.ZERO;
    
    @Column(name = "receipt_year")
    private Integer receiptYear = 0;
    
    @Column(name = "cash_book", length = 20)
    private String cashBook;
    
    @Column(name = "hospital_id")
    private Integer hospitalId;
    
    @Column(name = "bill_date")
    private ZonedDateTime billDate;
    
    @Id
    @Column(name = "requi_id", precision = 18, scale = 0)
    private BigDecimal requisitionId;
    
    @Id
    @Column(name = "requi_year")
    private Integer requisitionYear;
    
    @Column(name = "pat_hospital_id")
    private Integer patientHospitalId;
    
    @Column(name = "test_name", length = 100)
    private String testName;
    
    @Column(name = "sub_test_name", length = 100)
    private String subTestName;

	public BigDecimal getBillNo() {
		return billNo;
	}

	public void setBillNo(BigDecimal billNo) {
		this.billNo = billNo;
	}

	public Integer getBillYear() {
		return billYear;
	}

	public void setBillYear(Integer billYear) {
		this.billYear = billYear;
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

	public Double getQuantity() {
		return quantity;
	}

	public void setQuantity(Double quantity) {
		this.quantity = quantity;
	}

	public Double getChargePerSubtest() {
		return chargePerSubtest;
	}

	public void setChargePerSubtest(Double chargePerSubtest) {
		this.chargePerSubtest = chargePerSubtest;
	}

	public Double getGross() {
		return gross;
	}

	public void setGross(Double gross) {
		this.gross = gross;
	}

	public Double getDiscountPercentage() {
		return discountPercentage;
	}

	public void setDiscountPercentage(Double discountPercentage) {
		this.discountPercentage = discountPercentage;
	}

	public Double getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(Double discountAmount) {
		this.discountAmount = discountAmount;
	}

	public Double getNet() {
		return net;
	}

	public void setNet(Double net) {
		this.net = net;
	}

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

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public ZonedDateTime getBillDate() {
		return billDate;
	}

	public void setBillDate(ZonedDateTime billDate) {
		this.billDate = billDate;
	}

	public BigDecimal getRequisitionId() {
		return requisitionId;
	}

	public void setRequisitionId(BigDecimal requisitionId) {
		this.requisitionId = requisitionId;
	}

	public Integer getRequisitionYear() {
		return requisitionYear;
	}

	public void setRequisitionYear(Integer requisitionYear) {
		this.requisitionYear = requisitionYear;
	}

	public Integer getPatientHospitalId() {
		return patientHospitalId;
	}

	public void setPatientHospitalId(Integer patientHospitalId) {
		this.patientHospitalId = patientHospitalId;
	}

	public String getTestName() {
		return testName;
	}

	public void setTestName(String testName) {
		this.testName = testName;
	}

	public String getSubTestName() {
		return subTestName;
	}

	public void setSubTestName(String subTestName) {
		this.subTestName = subTestName;
	}

	public BillDetails(BigDecimal billNo, Integer billYear, Integer testId, Integer subTestId, Double quantity,
			Double chargePerSubtest, Double gross, Double discountPercentage, Double discountAmount, Double net,
			BigDecimal receiptNo, Integer receiptYear, String cashBook, Integer hospitalId, ZonedDateTime billDate,
			BigDecimal requisitionId, Integer requisitionYear, Integer patientHospitalId, String testName,
			String subTestName) {
		super();
		this.billNo = billNo;
		this.billYear = billYear;
		this.testId = testId;
		this.subTestId = subTestId;
		this.quantity = quantity;
		this.chargePerSubtest = chargePerSubtest;
		this.gross = gross;
		this.discountPercentage = discountPercentage;
		this.discountAmount = discountAmount;
		this.net = net;
		this.receiptNo = receiptNo;
		this.receiptYear = receiptYear;
		this.cashBook = cashBook;
		this.hospitalId = hospitalId;
		this.billDate = billDate;
		this.requisitionId = requisitionId;
		this.requisitionYear = requisitionYear;
		this.patientHospitalId = patientHospitalId;
		this.testName = testName;
		this.subTestName = subTestName;
	}

	public BillDetails() {
		super();
	}
    
    
}