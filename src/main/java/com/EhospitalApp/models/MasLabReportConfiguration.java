package com.EhospitalApp.models;

import org.hibernate.annotations.GeneratorType;

import jakarta.persistence.*;

@Entity
@Table(name = "mas_lab_report_configuration", schema = "laboratory")
public class MasLabReportConfiguration {
	
	
	@Id
    @Column(name = "hospital_id")
    private int hospitalId;

    
    @Column(name = "lab_centre_id")
    private int labCentreId;

    @Column(name = "header1")
    private String header1;
    
    @Column(name = "header2")
    private String header2;
    
    @Column(name = "header3")
    private String header3;
    
    @Column(name = "left_footer")
    private String leftFooter;
    
    @Column(name = "middle_footer")
    private String middleFooter;
    
    @Column(name = "right_footer")
    private String rightFooter;
    
    @Column(name = "bottom_info1")
    private String bottomInfo1;
    
    @Column(name = "bottom_info2")
    private String bottomInfo2;
    
    @Column(name = "bottom_info3")
    private String bottomInfo3;
    
    @Column(name = "logo_src")
    private String logoSrc;
    
    @Column(name = "logo_src1")
    private String logoSrc1;
    
    // Add these if needed
    @Column(name = "logo_src2")
    private String logoSrc2;
    
    @Column(name = "logo_src3")
    private String logoSrc3;

	public int getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(int hospitalId) {
		this.hospitalId = hospitalId;
	}

	public int getLabCentreId() {
		return labCentreId;
	}

	public void setLabCentreId(int labCentreId) {
		this.labCentreId = labCentreId;
	}

	public String getHeader1() {
		return header1;
	}

	public void setHeader1(String header1) {
		this.header1 = header1;
	}

	public String getHeader2() {
		return header2;
	}

	public void setHeader2(String header2) {
		this.header2 = header2;
	}

	public String getHeader3() {
		return header3;
	}

	public void setHeader3(String header3) {
		this.header3 = header3;
	}

	public String getLeftFooter() {
		return leftFooter;
	}

	public void setLeftFooter(String leftFooter) {
		this.leftFooter = leftFooter;
	}

	public String getMiddleFooter() {
		return middleFooter;
	}

	public void setMiddleFooter(String middleFooter) {
		this.middleFooter = middleFooter;
	}

	public String getRightFooter() {
		return rightFooter;
	}

	public void setRightFooter(String rightFooter) {
		this.rightFooter = rightFooter;
	}

	public String getBottomInfo1() {
		return bottomInfo1;
	}

	public void setBottomInfo1(String bottomInfo1) {
		this.bottomInfo1 = bottomInfo1;
	}

	public String getBottomInfo2() {
		return bottomInfo2;
	}

	public void setBottomInfo2(String bottomInfo2) {
		this.bottomInfo2 = bottomInfo2;
	}

	public String getBottomInfo3() {
		return bottomInfo3;
	}

	public void setBottomInfo3(String bottomInfo3) {
		this.bottomInfo3 = bottomInfo3;
	}

	public String getLogoSrc() {
		return logoSrc;
	}

	public void setLogoSrc(String logoSrc) {
		this.logoSrc = logoSrc;
	}

	public String getLogoSrc1() {
		return logoSrc1;
	}

	public void setLogoSrc1(String logoSrc1) {
		this.logoSrc1 = logoSrc1;
	}

	public String getLogoSrc2() {
		return logoSrc2;
	}

	public void setLogoSrc2(String logoSrc2) {
		this.logoSrc2 = logoSrc2;
	}

	public String getLogoSrc3() {
		return logoSrc3;
	}

	public void setLogoSrc3(String logoSrc3) {
		this.logoSrc3 = logoSrc3;
	}

	public MasLabReportConfiguration(int hospitalId, int labCentreId, String header1, String header2, String header3,
			String leftFooter, String middleFooter, String rightFooter, String bottomInfo1, String bottomInfo2,
			String bottomInfo3, String logoSrc, String logoSrc1, String logoSrc2, String logoSrc3) {
		super();
		this.hospitalId = hospitalId;
		this.labCentreId = labCentreId;
		this.header1 = header1;
		this.header2 = header2;
		this.header3 = header3;
		this.leftFooter = leftFooter;
		this.middleFooter = middleFooter;
		this.rightFooter = rightFooter;
		this.bottomInfo1 = bottomInfo1;
		this.bottomInfo2 = bottomInfo2;
		this.bottomInfo3 = bottomInfo3;
		this.logoSrc = logoSrc;
		this.logoSrc1 = logoSrc1;
		this.logoSrc2 = logoSrc2;
		this.logoSrc3 = logoSrc3;
	}

	public MasLabReportConfiguration() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
    
	
	
}
