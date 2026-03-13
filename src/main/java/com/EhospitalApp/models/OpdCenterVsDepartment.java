package com.EhospitalApp.models;

import jakarta.persistence.*;


@Entity
@Table(name = "opd_center_vs_department",schema = "public")
@IdClass(OpdCenterVsDepartmentId.class)
public class OpdCenterVsDepartment {

	@Id
	@Column(name = "centre_id")
	private Integer centreId;

	@Column(name = "centre_name")
	private String centreName;

	@Column(name = "hospital_id")
	private Integer hospitalId;

	@Id
	@Column(name = "dept_id")
	private Integer deptId;

	@Column(name = "dept_name")
	private String deptName;

	public Integer getCentreId() {
		return centreId;
	}

	public void setCentreId(Integer centreId) {
		this.centreId = centreId;
	}

	public String getCentreName() {
		return centreName;
	}

	public void setCentreName(String centreName) {
		this.centreName = centreName;
	}

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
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

	public OpdCenterVsDepartment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public OpdCenterVsDepartment(Integer centreId, String centreName, Integer hospitalId, Integer deptId,
			String deptName) {
		super();
		this.centreId = centreId;
		this.centreName = centreName;
		this.hospitalId = hospitalId;
		this.deptId = deptId;
		this.deptName = deptName;
	}

	
	
	
}
