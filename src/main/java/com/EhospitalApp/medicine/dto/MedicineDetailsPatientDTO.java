package com.EhospitalApp.medicine.dto;


public class MedicineDetailsPatientDTO {

    private String medicineType;
    private String medicineName;
    private String medicinePerDay;
    private String medicineQuantity;
    private String medicineDurationUnit;
    private String medicineAdvice;

    public MedicineDetailsPatientDTO() {}

    public MedicineDetailsPatientDTO(String medicineType, String medicineName, String medicinePerDay,
                                     String medicineQuantity, String medicineDurationUnit, String medicineAdvice) {
        this.medicineType = medicineType;
        this.medicineName = medicineName;
        this.medicinePerDay = medicinePerDay;
        this.medicineQuantity = medicineQuantity;
        this.medicineDurationUnit = medicineDurationUnit;
        this.medicineAdvice = medicineAdvice;
    }

    public String getMedicineType() {
        return medicineType;
    }

    public void setMedicineType(String medicineType) {
        this.medicineType = medicineType;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getMedicinePerDay() {
        return medicinePerDay;
    }

    public void setMedicinePerDay(String medicinePerDay) {
        this.medicinePerDay = medicinePerDay;
    }

    public String getMedicineQuantity() {
        return medicineQuantity;
    }

    public void setMedicineQuantity(String medicineQuantity) {
        this.medicineQuantity = medicineQuantity;
    }

    public String getMedicineDurationUnit() {
        return medicineDurationUnit;
    }

    public void setMedicineDurationUnit(String medicineDurationUnit) {
        this.medicineDurationUnit = medicineDurationUnit;
    }

    public String getMedicineAdvice() {
        return medicineAdvice;
    }

    public void setMedicineAdvice(String medicineAdvice) {
        this.medicineAdvice = medicineAdvice;
    }
}

