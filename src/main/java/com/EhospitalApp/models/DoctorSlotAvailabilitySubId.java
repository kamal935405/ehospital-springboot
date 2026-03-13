package com.EhospitalApp.models;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Embeddable
public class DoctorSlotAvailabilitySubId implements Serializable {

    @Column(name = "app_date")
    private LocalDate appDate;

    @Column(name = "hospital_id")
    private Integer hospitalId;

    @Column(name = "dept_id")
    private Integer deptId;

    @Column(name = "unit_id")
    private Integer unitId;

    @Column(name = "clinic_id")
    private Integer clinicId;

    @Column(name = "room_id")
    private Integer roomId;

    @Column(name = "doc_id")
    private Integer docId;

    @Column(name = "app_type")
    private Integer appType;

    

    public DoctorSlotAvailabilitySubId() {}



	public LocalDate getAppDate() {
		return appDate;
	}



	public void setAppDate(LocalDate appDate) {
		this.appDate = appDate;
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



	public Integer getUnitId() {
		return unitId;
	}



	public void setUnitId(Integer unitId) {
		this.unitId = unitId;
	}



	public Integer getClinicId() {
		return clinicId;
	}



	public void setClinicId(Integer clinicId) {
		this.clinicId = clinicId;
	}



	public Integer getRoomId() {
		return roomId;
	}



	public void setRoomId(Integer roomId) {
		this.roomId = roomId;
	}



	public Integer getDocId() {
		return docId;
	}



	public void setDocId(Integer docId) {
		this.docId = docId;
	}



	public Integer getAppType() {
		return appType;
	}



	public void setAppType(Integer appType) {
		this.appType = appType;
	}



	@Override
	public int hashCode() {
		return Objects.hash(appDate, appType, clinicId, deptId, docId, hospitalId, roomId, unitId);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DoctorSlotAvailabilitySubId other = (DoctorSlotAvailabilitySubId) obj;
		return Objects.equals(appDate, other.appDate) && Objects.equals(appType, other.appType)
				&& Objects.equals(clinicId, other.clinicId) && Objects.equals(deptId, other.deptId)
				&& Objects.equals(docId, other.docId) && Objects.equals(hospitalId, other.hospitalId)
				&& Objects.equals(roomId, other.roomId) && Objects.equals(unitId, other.unitId);
	}



	@Override
	public String toString() {
		return "DoctorSlotAvailabilitySubId [appDate=" + appDate + ", hospitalId=" + hospitalId + ", deptId=" + deptId
				+ ", unitId=" + unitId + ", clinicId=" + clinicId + ", roomId=" + roomId + ", docId=" + docId
				+ ", appType=" + appType + "]";
	}
	
	
	
	
	
    
    
    

   
}

