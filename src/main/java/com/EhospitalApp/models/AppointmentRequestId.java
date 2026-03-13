package com.EhospitalApp.models;
import java.io.Serializable;
import java.math.BigDecimal;

public class AppointmentRequestId implements Serializable {
	
	 private BigDecimal appointmentId;
	    private Short hospitalId;
		public BigDecimal getAppointmentId() {
			return appointmentId;
		}
		public void setAppointmentId(BigDecimal appointmentId) {
			this.appointmentId = appointmentId;
		}
		public Short getHospitalId() {
			return hospitalId;
		}
		public void setHospitalId(Short hospitalId) {
			this.hospitalId = hospitalId;
		}
	    
	    
	    

}
