package com.EhospitalApp.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@Table(name = "mas_department_clinic", schema = "appointment")
@IdClass(MasDepartmentClinicId.class)
public class MasDepartmentClinic {
	
	
	@Id
    @Column(name = "dept_id")
    private Integer deptId;

    @Id
    @Column(name = "hospital_id")
    private Integer hospitalId;

    @Column(name = "clinic_id")
    private Integer clinicId;

    @Column(name = "day_limit")
    private Integer dayLimit;

	public Integer getDeptId() {
		return deptId;
	}

	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public Integer getClinicId() {
		return clinicId;
	}

	public void setClinicId(Integer clinicId) {
		this.clinicId = clinicId;
	}

	public Integer getDayLimit() {
		return dayLimit;
	}

	public void setDayLimit(Integer dayLimit) {
		this.dayLimit = dayLimit;
	}

	public MasDepartmentClinic(Integer deptId, Integer hospitalId, Integer clinicId, Integer dayLimit) {
		super();
		this.deptId = deptId;
		this.hospitalId = hospitalId;
		this.clinicId = clinicId;
		this.dayLimit = dayLimit;
	}

	public MasDepartmentClinic() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
    
    

}
