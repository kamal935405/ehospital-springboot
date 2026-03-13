package com.EhospitalApp.dto;

public class CasualtyPatientDTO {
	
    private String mlc;
    private String mlcNo;

    private Integer deptId;
    private String deptName;

    private String visitDate;
    private String visitTime;
	public String getMlc() {
		return mlc;
	}
	public void setMlc(String mlc) {
		this.mlc = mlc;
	}
	public String getMlcNo() {
		return mlcNo;
	}
	public void setMlcNo(String mlcNo) {
		this.mlcNo = mlcNo;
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
	public String getVisitDate() {
		return visitDate;
	}
	public void setVisitDate(String visitDate) {
		this.visitDate = visitDate;
	}
	public String getVisitTime() {
		return visitTime;
	}
	public void setVisitTime(String visitTime) {
		this.visitTime = visitTime;
	}
	public CasualtyPatientDTO(String mlc, String mlcNo,  Integer deptId,
			String deptName, String visitDate, String visitTime) {
		super();
		this.mlc = mlc;
		this.mlcNo = mlcNo;
		
		this.deptId = deptId;
		this.deptName = deptName;
		this.visitDate = visitDate;
		this.visitTime = visitTime;
	}
	public CasualtyPatientDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
    
	

}
