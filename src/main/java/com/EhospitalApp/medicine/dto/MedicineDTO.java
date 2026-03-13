package com.EhospitalApp.medicine.dto;

import com.EhospitalApp.medicine.models.MedicineDetailsPatientFinal;

public class MedicineDTO {
	
	private Integer id;
    private String medicationDrugname;
    private String medicationAdvise;
    private String medicationDuration;
    private String medicationFrequency;
    private String medicationDoses;
    private Integer medicationTotal;
    private Integer prescriptionId;
    
    public MedicineDTO(MedicineDetailsPatientFinal medicine) {
        this.id = medicine.getId();
        this.medicationDrugname = medicine.getMedicationDrugname();
        this.medicationAdvise = medicine.getMedicationAdvise();
        this.medicationDuration = medicine.getMedicationDuration();
        this.medicationFrequency = medicine.getMedicationFrequency();
        this.medicationDoses = medicine.getMedicationDoses();
       // this.medicationTotal = medicine.getMedicationTotal();
        this.prescriptionId = medicine.getPrescription().getId();
    }

    
    
    
	public MedicineDTO() {
		super();
		// TODO Auto-generated constructor stub
	}




	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getMedicationDrugname() {
		return medicationDrugname;
	}

	public void setMedicationDrugname(String medicationDrugname) {
		this.medicationDrugname = medicationDrugname;
	}

	public String getMedicationAdvise() {
		return medicationAdvise;
	}

	public void setMedicationAdvise(String medicationAdvise) {
		this.medicationAdvise = medicationAdvise;
	}

	public String getMedicationDuration() {
		return medicationDuration;
	}

	public void setMedicationDuration(String medicationDuration) {
		this.medicationDuration = medicationDuration;
	}

	public String getMedicationFrequency() {
		return medicationFrequency;
	}

	public void setMedicationFrequency(String medicationFrequency) {
		this.medicationFrequency = medicationFrequency;
	}

	public String getMedicationDoses() {
		return medicationDoses;
	}

	public void setMedicationDoses(String medicationDoses) {
		this.medicationDoses = medicationDoses;
	}

	public Integer getMedicationTotal() {
		return medicationTotal;
	}

	public void setMedicationTotal(Integer medicationTotal) {
		this.medicationTotal = medicationTotal;
	}

	public Integer getPrescriptionId() {
		return prescriptionId;
	}

	public void setPrescriptionId(Integer prescriptionId) {
		this.prescriptionId = prescriptionId;
	}

	
    
    
    

}
