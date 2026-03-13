package com.EhospitalApp.lab.models;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@SuppressWarnings("serial")
@Embeddable
public class CoreLabResultDetailsVerifyId implements Serializable{
	
	@Column(name = "uhid", length = 45, nullable = false)
	private String uhid;
    @Column(name = "sample_no")
    private String sampleNo;
    @Column(name = "test_id", nullable = false)
    private Integer testId;
    @Column(name = "sub_test_id", nullable = false)
    private Integer subTestId;
    @Column(name = "sample_quality_slno", precision = 19, scale = 0, nullable = false)
    private BigDecimal sampleQualitySlno;
    @Column(name = "sample_quality_sl_year", nullable = false)
    private Integer sampleQualitySlYear;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CoreLabResultDetailsVerifyId)) return false;
        CoreLabResultDetailsVerifyId that = (CoreLabResultDetailsVerifyId) o;
        return Objects.equals(uhid, that.uhid) &&
               Objects.equals(sampleNo, that.sampleNo) &&
               Objects.equals(testId, that.testId) &&
               Objects.equals(subTestId, that.subTestId) &&
               Objects.equals(sampleQualitySlno, that.sampleQualitySlno) &&
               Objects.equals(sampleQualitySlYear, that.sampleQualitySlYear);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uhid, sampleNo, testId, subTestId, sampleQualitySlno, sampleQualitySlYear);
    }

	public String getUhid() {
		return uhid;
	}

	public void setUhid(String uhid) {
		this.uhid = uhid;
	}

	public String getSampleNo() {
		return sampleNo;
	}

	public void setSampleNo(String sampleNo) {
		this.sampleNo = sampleNo;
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

	public CoreLabResultDetailsVerifyId(String uhid, String sampleNo, Integer testId, Integer subTestId,
			BigDecimal sampleQualitySlno, Integer sampleQualitySlYear) {
		super();
		this.uhid = uhid;
		this.sampleNo = sampleNo;
		this.testId = testId;
		this.subTestId = subTestId;
		this.sampleQualitySlno = sampleQualitySlno;
		this.sampleQualitySlYear = sampleQualitySlYear;
	}

	public CoreLabResultDetailsVerifyId() {
		
	}

	@Override
	public String toString() {
		return "CoreLabResultDetailsVerifyId [uhid=" + uhid + ", sampleNo=" + sampleNo + ", testId=" + testId
				+ ", subTestId=" + subTestId + ", sampleQualitySlno=" + sampleQualitySlno + ", sampleQualitySlYear="
				+ sampleQualitySlYear + "]";
	}

	
    
    
    
}
