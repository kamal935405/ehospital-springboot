package com.EhospitalApp.models;

import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.*;


@Entity
@Table(name = "ward_admission", schema = "public")
@IdClass(WardAdmissionPK.class)
public class WardAdmission {
	
	
	    @Id
	    @Column(name = "hospital_id", nullable = false)
	    private Integer hospitalId;

	    @Id
	    @Column(name = "reg_no", nullable = false, length = 50)
	    private String regNo;

	    @Id
	    @Column(name = "ipd_admission_id", nullable = false, precision = 18, scale = 0)
	    private Long ipdAdmissionId;

	    @Id
	    @Column(name = "admission_date", nullable = false)
	    private LocalDateTime admissionDate;

	    @Id
	    @Column(name = "admission_time", nullable = false)
	    private LocalTime admissionTime;

	    @Column(name = "ward_id", nullable = false)
	    private Integer wardId;

	    @Column(name = "release_date")
	    private LocalDateTime releaseDate;

	    @Column(name = "release_cause", length = 1)
	    private String releaseCause;

	    @Column(name = "userid", length = 50)
	    private String userId;

	    @Column(name = "org_admission_date_for_uncheck")
	    private LocalDateTime orgAdmissionDateForUncheck;

	    @Column(name = "org_release_date_for_uncheck")
	    private LocalDateTime orgReleaseDateForUncheck;

	    @Column(name = "is_unchecked")
	    private Integer isUnchecked = 0;

	    @Column(name = "is_cancelled")
	    private Integer isCancelled = 0;

	    @Column(name = "cancelled_date")
	    private LocalDateTime cancelledDate;

	    @Column(name = "dept_id")
	    private Integer deptId;

	    @Column(name = "unit_id")
	    private Integer unitId;

	    @Column(name = "hl7_update")
	    private Integer hl7Update = 0;

	    @Column(name = "trans_admit", length = 1)
	    private String transAdmit = "A";
	    
	    @OneToOne(fetch = FetchType.LAZY)
	    @JoinColumns({
	        @JoinColumn(name = "hospital_id", referencedColumnName = "hospital_id", insertable = false, updatable = false),
	        @JoinColumn(name = "ipd_admission_id", referencedColumnName = "ipd_admission_id", insertable = false, updatable = false),
	        @JoinColumn(name = "reg_no", referencedColumnName = "reg_no", insertable = false, updatable = false)
	    })
	    private IpdPatientAdmissionDetail ipdPatientAdmissionDetail;

	    // Constructors
	    public WardAdmission() {}

	    public WardAdmission(Integer hospitalId, String regNo, Long ipdAdmissionId, LocalDateTime admissionDate, LocalTime admissionTime) {
	        this.hospitalId = hospitalId;
	        this.regNo = regNo;
	        this.ipdAdmissionId = ipdAdmissionId;
	        this.admissionDate = admissionDate;
	        this.admissionTime = admissionTime;
	    }
	    
	    
	    public IpdPatientAdmissionDetail getIpdPatientAdmissionDetail() {
	        return ipdPatientAdmissionDetail;
	    }

	    public void setIpdPatientAdmissionDetail(IpdPatientAdmissionDetail ipdPatientAdmissionDetail) {
	        this.ipdPatientAdmissionDetail = ipdPatientAdmissionDetail;
	    }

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

		public LocalDateTime getAdmissionDate() {
			return admissionDate;
		}

		public void setAdmissionDate(LocalDateTime admissionDate) {
			this.admissionDate = admissionDate;
		}

		public LocalTime getAdmissionTime() {
			return admissionTime;
		}

		public void setAdmissionTime(LocalTime admissionTime) {
			this.admissionTime = admissionTime;
		}

		public Integer getWardId() {
			return wardId;
		}

		public void setWardId(Integer wardId) {
			this.wardId = wardId;
		}

		public LocalDateTime getReleaseDate() {
			return releaseDate;
		}

		public void setReleaseDate(LocalDateTime releaseDate) {
			this.releaseDate = releaseDate;
		}

		public String getReleaseCause() {
			return releaseCause;
		}

		public void setReleaseCause(String releaseCause) {
			this.releaseCause = releaseCause;
		}

		public String getUserId() {
			return userId;
		}

		public void setUserId(String userId) {
			this.userId = userId;
		}

		public LocalDateTime getOrgAdmissionDateForUncheck() {
			return orgAdmissionDateForUncheck;
		}

		public void setOrgAdmissionDateForUncheck(LocalDateTime orgAdmissionDateForUncheck) {
			this.orgAdmissionDateForUncheck = orgAdmissionDateForUncheck;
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

		public Integer getHl7Update() {
			return hl7Update;
		}

		public void setHl7Update(Integer hl7Update) {
			this.hl7Update = hl7Update;
		}

		public String getTransAdmit() {
			return transAdmit;
		}

		public void setTransAdmit(String transAdmit) {
			this.transAdmit = transAdmit;
		}
	    
	    
	    

}
