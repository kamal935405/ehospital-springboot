package com.EhospitalApp.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "bed_occupancy", schema = "public")
public class BedOccupancy {

    @Column(name = "hospital_id")
    private Integer hospitalId;

    @Column(name = "reg_no")
    private String regNo;

    @Id
    @Column(name = "ipd_admission_id")
    private Long ipdAdmissionId;

    @Column(name = "bedid")
    private Integer bedId;

    @Column(name = "occupancydate")
    private LocalDateTime occupancyDate;

    @Column(name = "releasedate")
    private LocalDateTime releaseDate;

    @Column(name = "occupied")
    private String occupied;

    @Column(name = "userid")
    private String userId;

    @Column(name = "entrytime")
    private LocalTime entryTime;

    @Column(name = "bed_type_id")
    private Integer bedTypeId;

    @Column(name = "org_occupancy_date_for_uncheck")
    private LocalDateTime orgOccupancyDateForUncheck;

    @Column(name = "org_release_date_for_uncheck")
    private LocalDateTime orgReleaseDateForUncheck;

    @Column(name = "is_unchecked")
    private Integer isUnchecked;

    @Column(name = "is_cancelled")
    private Integer isCancelled;

    @Column(name = "cancelled_date")
    private LocalDateTime cancelledDate;

    @Column(name = "transfer_to_floor")
    private String transferToFloor;

    @Column(name = "bed_chrg_details")
    private String bedChargeDetails;

    @Column(name = "dept_id")
    private Integer deptId;

    @Column(name = "ward_id")
    private Integer wardId;

    @Column(name = "unit_id")
    private Integer unitId;

    @Column(name = "p_catid")
    private Integer pCatId;

    @Column(name = "p_subcatid")
    private Integer pSubCatId;

    @Column(name = "bed_chng_seq")
    private Integer bedChangeSeq;

    @Column(name = "is_cancel")
    private Integer isCancel;

    @Column(name = "cancel_by")
    private Integer cancelBy;

    @Column(name = "bed_swap")
    private String bedSwap;

    @Column(name = "swap_frm_bedid")
    private Integer swapFromBedId;

    @Column(name = "test_id")
    private Integer testId;

    @Column(name = "sub_test_id")
    private Integer subTestId;

    @Column(name = "test_name")
    private String testName;

    @Column(name = "sub_test_name")
    private String subTestName;

    @Column(name = "requi_id")
    private Integer requiId;

    @Column(name = "requi_year")
    private Integer requiYear;

    @Column(name = "calculation_date")
    private LocalDateTime calculationDate;

    @Column(name = "hl7_update")
    private Integer hl7Update;

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getRegNo() {
		return regNo;
	}

	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

	public Long getIpdAdmissionId() {
		return ipdAdmissionId;
	}

	public void setIpdAdmissionId(Long ipdAdmissionId) {
		this.ipdAdmissionId = ipdAdmissionId;
	}

	public Integer getBedId() {
		return bedId;
	}

	public void setBedId(Integer bedId) {
		this.bedId = bedId;
	}

	public LocalDateTime getOccupancyDate() {
		return occupancyDate;
	}

	public void setOccupancyDate(LocalDateTime occupancyDate) {
		this.occupancyDate = occupancyDate;
	}

	public LocalDateTime getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(LocalDateTime releaseDate) {
		this.releaseDate = releaseDate;
	}

	public String getOccupied() {
		return occupied;
	}

	public void setOccupied(String occupied) {
		this.occupied = occupied;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public LocalTime getEntryTime() {
		return entryTime;
	}

	public void setEntryTime(LocalTime entryTime) {
		this.entryTime = entryTime;
	}

	public Integer getBedTypeId() {
		return bedTypeId;
	}

	public void setBedTypeId(Integer bedTypeId) {
		this.bedTypeId = bedTypeId;
	}

	public LocalDateTime getOrgOccupancyDateForUncheck() {
		return orgOccupancyDateForUncheck;
	}

	public void setOrgOccupancyDateForUncheck(LocalDateTime orgOccupancyDateForUncheck) {
		this.orgOccupancyDateForUncheck = orgOccupancyDateForUncheck;
	}

	public LocalDateTime getOrgReleaseDateForUncheck() {
		return orgReleaseDateForUncheck;
	}

	public void setOrgReleaseDateForUncheck(LocalDateTime orgReleaseDateForUncheck) {
		this.orgReleaseDateForUncheck = orgReleaseDateForUncheck;
	}

	public Integer getIsUnchecked() {
		return isUnchecked;
	}

	public void setIsUnchecked(Integer isUnchecked) {
		this.isUnchecked = isUnchecked;
	}

	public Integer getIsCancelled() {
		return isCancelled;
	}

	public void setIsCancelled(Integer isCancelled) {
		this.isCancelled = isCancelled;
	}

	public LocalDateTime getCancelledDate() {
		return cancelledDate;
	}

	public void setCancelledDate(LocalDateTime cancelledDate) {
		this.cancelledDate = cancelledDate;
	}

	public String getTransferToFloor() {
		return transferToFloor;
	}

	public void setTransferToFloor(String transferToFloor) {
		this.transferToFloor = transferToFloor;
	}

	public String getBedChargeDetails() {
		return bedChargeDetails;
	}

	public void setBedChargeDetails(String bedChargeDetails) {
		this.bedChargeDetails = bedChargeDetails;
	}

	public Integer getDeptId() {
		return deptId;
	}

	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}

	public Integer getWardId() {
		return wardId;
	}

	public void setWardId(Integer wardId) {
		this.wardId = wardId;
	}

	public Integer getUnitId() {
		return unitId;
	}

	public void setUnitId(Integer unitId) {
		this.unitId = unitId;
	}

	public Integer getpCatId() {
		return pCatId;
	}

	public void setpCatId(Integer pCatId) {
		this.pCatId = pCatId;
	}

	public Integer getpSubCatId() {
		return pSubCatId;
	}

	public void setpSubCatId(Integer pSubCatId) {
		this.pSubCatId = pSubCatId;
	}

	public Integer getBedChangeSeq() {
		return bedChangeSeq;
	}

	public void setBedChangeSeq(Integer bedChangeSeq) {
		this.bedChangeSeq = bedChangeSeq;
	}

	public Integer getIsCancel() {
		return isCancel;
	}

	public void setIsCancel(Integer isCancel) {
		this.isCancel = isCancel;
	}

	public Integer getCancelBy() {
		return cancelBy;
	}

	public void setCancelBy(Integer cancelBy) {
		this.cancelBy = cancelBy;
	}

	public String getBedSwap() {
		return bedSwap;
	}

	public void setBedSwap(String bedSwap) {
		this.bedSwap = bedSwap;
	}

	public Integer getSwapFromBedId() {
		return swapFromBedId;
	}

	public void setSwapFromBedId(Integer swapFromBedId) {
		this.swapFromBedId = swapFromBedId;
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

	public Integer getRequiId() {
		return requiId;
	}

	public void setRequiId(Integer requiId) {
		this.requiId = requiId;
	}

	public Integer getRequiYear() {
		return requiYear;
	}

	public void setRequiYear(Integer requiYear) {
		this.requiYear = requiYear;
	}

	public LocalDateTime getCalculationDate() {
		return calculationDate;
	}

	public void setCalculationDate(LocalDateTime calculationDate) {
		this.calculationDate = calculationDate;
	}

	public Integer getHl7Update() {
		return hl7Update;
	}

	public void setHl7Update(Integer hl7Update) {
		this.hl7Update = hl7Update;
	}

   
}
