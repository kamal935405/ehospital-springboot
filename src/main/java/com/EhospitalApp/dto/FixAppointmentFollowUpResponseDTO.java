package com.EhospitalApp.dto;

public class FixAppointmentFollowUpResponseDTO {
	
	    private Integer errorCode;
	    private Integer appointmentId;
	    private Integer queueNo;
	    private String errorString;

	    private String appDate;      
	    private String appTime;       // out_app_time_str
	    private String hid;

	    // --- Department / Clinic / Doctor Info ---
	    private String deptName;
	    private String clinicName;
	    private String docName;
	    private String roomName;
	    private String unitName;

	    // --- Patient Info ---
	    private String patientName;
	    private Integer sexId;
	    private String p_dob;                // p_dob
	    private String patientCurrentAge;
	    private String p_address;            // p_address
	    private String p_mobile_no;           // p_mobile_no
	    private String email_addr;              // email_addr

	    // --- Demographic Info ---
	    private String scode;
	    private Integer pSubCatId;
	    private Integer raceId;

	    // --- Family Details ---
	    private String fathersName;
	    private String mothersName;
	    private String guardianRel;
		public Integer getErrorCode() {
			return errorCode;
		}
		public void setErrorCode(Integer errorCode) {
			this.errorCode = errorCode;
		}
		public Integer getAppointmentId() {
			return appointmentId;
		}
		public void setAppointmentId(Integer appointmentId) {
			this.appointmentId = appointmentId;
		}
		public Integer getQueueNo() {
			return queueNo;
		}
		public void setQueueNo(Integer queueNo) {
			this.queueNo = queueNo;
		}
		public String getErrorString() {
			return errorString;
		}
		public void setErrorString(String errorString) {
			this.errorString = errorString;
		}
		public String getAppDate() {
			return appDate;
		}
		public void setAppDate(String appDate) {
			this.appDate = appDate;
		}
		public String getAppTime() {
			return appTime;
		}
		public void setAppTime(String appTime) {
			this.appTime = appTime;
		}
		public String getHid() {
			return hid;
		}
		public void setHid(String hid) {
			this.hid = hid;
		}
		public String getDeptName() {
			return deptName;
		}
		public void setDeptName(String deptName) {
			this.deptName = deptName;
		}
		public String getClinicName() {
			return clinicName;
		}
		public void setClinicName(String clinicName) {
			this.clinicName = clinicName;
		}
		public String getDocName() {
			return docName;
		}
		public void setDocName(String docName) {
			this.docName = docName;
		}
		public String getRoomName() {
			return roomName;
		}
		public void setRoomName(String roomName) {
			this.roomName = roomName;
		}
		public String getUnitName() {
			return unitName;
		}
		public void setUnitName(String unitName) {
			this.unitName = unitName;
		}
		public String getPatientName() {
			return patientName;
		}
		public void setPatientName(String patientName) {
			this.patientName = patientName;
		}
		public Integer getSexId() {
			return sexId;
		}
		public void setSexId(Integer sexId) {
			this.sexId = sexId;
		}
		public String getP_dob() {
			return p_dob;
		}
		public void setP_dob(String p_dob) {
			this.p_dob = p_dob;
		}
		public String getPatientCurrentAge() {
			return patientCurrentAge;
		}
		public void setPatientCurrentAge(String patientCurrentAge) {
			this.patientCurrentAge = patientCurrentAge;
		}
		public String getP_address() {
			return p_address;
		}
		public void setP_address(String p_address) {
			this.p_address = p_address;
		}
		public String getP_mobile_no() {
			return p_mobile_no;
		}
		public void setP_mobile_no(String p_mobile_no) {
			this.p_mobile_no = p_mobile_no;
		}
		public String getEmail_addr() {
			return email_addr;
		}
		public void setEmail_addr(String email_addr) {
			this.email_addr = email_addr;
		}
		public String getScode() {
			return scode;
		}
		public void setScode(String scode) {
			this.scode = scode;
		}
		public Integer getpSubCatId() {
			return pSubCatId;
		}
		public void setpSubCatId(Integer pSubCatId) {
			this.pSubCatId = pSubCatId;
		}
		public Integer getRaceId() {
			return raceId;
		}
		public void setRaceId(Integer raceId) {
			this.raceId = raceId;
		}
		public String getFathersName() {
			return fathersName;
		}
		public void setFathersName(String fathersName) {
			this.fathersName = fathersName;
		}
		public String getMothersName() {
			return mothersName;
		}
		public void setMothersName(String mothersName) {
			this.mothersName = mothersName;
		}
		public String getGuardianRel() {
			return guardianRel;
		}
		public void setGuardianRel(String guardianRel) {
			this.guardianRel = guardianRel;
		}
		public FixAppointmentFollowUpResponseDTO(Integer errorCode, Integer appointmentId, Integer queueNo,
				String errorString, String appDate, String appTime, String hid, String deptName, String clinicName,
				String docName, String roomName, String unitName, String patientName, Integer sexId, String p_dob,
				String patientCurrentAge, String p_address, String p_mobile_no, String email_addr, String scode,
				Integer pSubCatId, Integer raceId, String fathersName, String mothersName, String guardianRel) {
			super();
			this.errorCode = errorCode;
			this.appointmentId = appointmentId;
			this.queueNo = queueNo;
			this.errorString = errorString;
			this.appDate = appDate;
			this.appTime = appTime;
			this.hid = hid;
			this.deptName = deptName;
			this.clinicName = clinicName;
			this.docName = docName;
			this.roomName = roomName;
			this.unitName = unitName;
			this.patientName = patientName;
			this.sexId = sexId;
			this.p_dob = p_dob;
			this.patientCurrentAge = patientCurrentAge;
			this.p_address = p_address;
			this.p_mobile_no = p_mobile_no;
			this.email_addr = email_addr;
			this.scode = scode;
			this.pSubCatId = pSubCatId;
			this.raceId = raceId;
			this.fathersName = fathersName;
			this.mothersName = mothersName;
			this.guardianRel = guardianRel;
		}
		public FixAppointmentFollowUpResponseDTO() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
	    
	    
	    
	    
	    

}
