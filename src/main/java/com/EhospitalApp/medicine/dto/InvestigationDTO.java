package com.EhospitalApp.medicine.dto;

import com.EhospitalApp.medicine.models.PatientInvestigation;

public class InvestigationDTO {
	
		private Integer id;
	    private String investTestname;
	    private String investSubtestname;
	    private Integer prescriptionId;
	    
	    public InvestigationDTO(PatientInvestigation investigation) {
	        this.id = investigation.getId();
	       // this.investTestname = investigation.getInvestTestname();
	        this.investSubtestname = investigation.getInvestSubtestname();
	        this.prescriptionId = investigation.getPrescription().getId();
	    }

	    
	    
	    
		public InvestigationDTO() {
			super();
			// TODO Auto-generated constructor stub
		}




		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getInvestTestname() {
			return investTestname;
		}

		public void setInvestTestname(String investTestname) {
			this.investTestname = investTestname;
		}

		public String getInvestSubtestname() {
			return investSubtestname;
		}

		public void setInvestSubtestname(String investSubtestname) {
			this.investSubtestname = investSubtestname;
		}

		public Integer getPrescriptionId() {
			return prescriptionId;
		}

		public void setPrescriptionId(Integer prescriptionId) {
			this.prescriptionId = prescriptionId;
		}
	    
	    

}
