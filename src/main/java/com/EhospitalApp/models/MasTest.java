package com.EhospitalApp.models;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "mas_test", schema = "public")
@IdClass(TestId.class)
public class MasTest {
	
	
	    @Id
	    @Column(name = "test_id", nullable = false)
	    private Integer testId;
	    
	    @Id
	    @Column(name = "hospital_id", nullable = false, columnDefinition = "integer default 0")
	    private Integer hospitalId;
	    
	    @Column(name = "test_name", nullable = false, length = 100)
	    private String testName;
	    
	    @Column(name = "test_description", columnDefinition = "text")
	    private String testDescription;
	    
	    @Column(name = "test_availability", length = 1)
	    private String testAvailability;
	    
	    @Column(name = "gr_id")
	    private Integer grId;
	    
	    @Column(name = "booking_type", length = 1)
	    private String bookingType;
	    
	    @Column(name = "lab_yn", length = 1)
	    private String labYn;
	    
	    @Column(name = "radio_yn", length = 1)
	    private String radioYn;
	    
	    @Column(name = "cash_yn", length = 1)
	    private String cashYn;
	    
	    @Column(name = "surgery_yn", length = 1)
	    private String surgeryYn;
	    
	    @Column(name = "immunization_yn", length = 1)
	    private String immunizationYn;
	    
	    @Column(name = "is_icu", length = 1)
	    private String isIcu;
	    
	    @Column(name = "head_of_account", columnDefinition = "integer default 1")
	    private Integer headOfAccount;
	    
	    @Column(name = "is_endoscopy", length = 1, columnDefinition = "varchar(1) default 'N'")
	    private String isEndoscopy;
	    
	    @Column(name = "display_category", columnDefinition = "integer default 0")
	    private Integer displayCategory;
	    
	    @Column(name = "report_verification_required_yn", length = 1)
	    private String reportVerificationRequiredYn;
	    
	    @Column(name = "is_pharmacy", length = 1)
	    private String isPharmacy;
	    
	    @Column(name = "is_daycare_service", length = 1, columnDefinition = "bpchar(1) default 'N'")
	    private String isDaycareService;
	    
	    @Column(name = "is_dietary", length = 1)
	    private String isDietary;
	    
	    @Column(name = "is_active", length = 1, columnDefinition = "bpchar(1) default 'Y'")
	    private String isActive;
	    
	    @Column(name = "is_billing", length = 1)
	    private String isBilling;
	    
	    @Column(name = "is_bloodbank")
	    private Integer isBloodbank;
	    
	    @Column(name = "is_billing_required_for_rad", nullable = false, columnDefinition = "boolean default true")
	    private Boolean isBillingRequiredForRad;
	    
	    @Column(name = "old_test_id")
	    private Integer oldTestId;
	    
	    @Column(name = "ris_booking_start_date")
	    private LocalDate risBookingStartDate;

		public Integer getTestId() {
			return testId;
		}

		public void setTestId(Integer testId) {
			this.testId = testId;
		}

		public Integer getHospitalId() {
			return hospitalId;
		}

		public void setHospitalId(Integer hospitalId) {
			this.hospitalId = hospitalId;
		}

		public String getTestName() {
			return testName;
		}

		public void setTestName(String testName) {
			this.testName = testName;
		}

		public String getTestDescription() {
			return testDescription;
		}

		public void setTestDescription(String testDescription) {
			this.testDescription = testDescription;
		}

		public String getTestAvailability() {
			return testAvailability;
		}

		public void setTestAvailability(String testAvailability) {
			this.testAvailability = testAvailability;
		}

		public Integer getGrId() {
			return grId;
		}

		public void setGrId(Integer grId) {
			this.grId = grId;
		}

		public String getBookingType() {
			return bookingType;
		}

		public void setBookingType(String bookingType) {
			this.bookingType = bookingType;
		}

		public String getLabYn() {
			return labYn;
		}

		public void setLabYn(String labYn) {
			this.labYn = labYn;
		}

		public String getRadioYn() {
			return radioYn;
		}

		public void setRadioYn(String radioYn) {
			this.radioYn = radioYn;
		}

		public String getCashYn() {
			return cashYn;
		}

		public void setCashYn(String cashYn) {
			this.cashYn = cashYn;
		}

		public String getSurgeryYn() {
			return surgeryYn;
		}

		public void setSurgeryYn(String surgeryYn) {
			this.surgeryYn = surgeryYn;
		}

		public String getImmunizationYn() {
			return immunizationYn;
		}

		public void setImmunizationYn(String immunizationYn) {
			this.immunizationYn = immunizationYn;
		}

		public String getIsIcu() {
			return isIcu;
		}

		public void setIsIcu(String isIcu) {
			this.isIcu = isIcu;
		}

		public Integer getHeadOfAccount() {
			return headOfAccount;
		}

		public void setHeadOfAccount(Integer headOfAccount) {
			this.headOfAccount = headOfAccount;
		}

		public String getIsEndoscopy() {
			return isEndoscopy;
		}

		public void setIsEndoscopy(String isEndoscopy) {
			this.isEndoscopy = isEndoscopy;
		}

		public Integer getDisplayCategory() {
			return displayCategory;
		}

		public void setDisplayCategory(Integer displayCategory) {
			this.displayCategory = displayCategory;
		}

		public String getReportVerificationRequiredYn() {
			return reportVerificationRequiredYn;
		}

		public void setReportVerificationRequiredYn(String reportVerificationRequiredYn) {
			this.reportVerificationRequiredYn = reportVerificationRequiredYn;
		}

		public String getIsPharmacy() {
			return isPharmacy;
		}

		public void setIsPharmacy(String isPharmacy) {
			this.isPharmacy = isPharmacy;
		}

		public String getIsDaycareService() {
			return isDaycareService;
		}

		public void setIsDaycareService(String isDaycareService) {
			this.isDaycareService = isDaycareService;
		}

		public String getIsDietary() {
			return isDietary;
		}

		public void setIsDietary(String isDietary) {
			this.isDietary = isDietary;
		}

		public String getIsActive() {
			return isActive;
		}

		public void setIsActive(String isActive) {
			this.isActive = isActive;
		}

		public String getIsBilling() {
			return isBilling;
		}

		public void setIsBilling(String isBilling) {
			this.isBilling = isBilling;
		}

		public Integer getIsBloodbank() {
			return isBloodbank;
		}

		public void setIsBloodbank(Integer isBloodbank) {
			this.isBloodbank = isBloodbank;
		}

		public Boolean getIsBillingRequiredForRad() {
			return isBillingRequiredForRad;
		}

		public void setIsBillingRequiredForRad(Boolean isBillingRequiredForRad) {
			this.isBillingRequiredForRad = isBillingRequiredForRad;
		}

		public Integer getOldTestId() {
			return oldTestId;
		}

		public void setOldTestId(Integer oldTestId) {
			this.oldTestId = oldTestId;
		}

		public LocalDate getRisBookingStartDate() {
			return risBookingStartDate;
		}

		public void setRisBookingStartDate(LocalDate risBookingStartDate) {
			this.risBookingStartDate = risBookingStartDate;
		}

		public MasTest(Integer testId, Integer hospitalId, String testName, String testDescription,
				String testAvailability, Integer grId, String bookingType, String labYn, String radioYn, String cashYn,
				String surgeryYn, String immunizationYn, String isIcu, Integer headOfAccount, String isEndoscopy,
				Integer displayCategory, String reportVerificationRequiredYn, String isPharmacy,
				String isDaycareService, String isDietary, String isActive, String isBilling, Integer isBloodbank,
				Boolean isBillingRequiredForRad, Integer oldTestId, LocalDate risBookingStartDate) {
			super();
			this.testId = testId;
			this.hospitalId = hospitalId;
			this.testName = testName;
			this.testDescription = testDescription;
			this.testAvailability = testAvailability;
			this.grId = grId;
			this.bookingType = bookingType;
			this.labYn = labYn;
			this.radioYn = radioYn;
			this.cashYn = cashYn;
			this.surgeryYn = surgeryYn;
			this.immunizationYn = immunizationYn;
			this.isIcu = isIcu;
			this.headOfAccount = headOfAccount;
			this.isEndoscopy = isEndoscopy;
			this.displayCategory = displayCategory;
			this.reportVerificationRequiredYn = reportVerificationRequiredYn;
			this.isPharmacy = isPharmacy;
			this.isDaycareService = isDaycareService;
			this.isDietary = isDietary;
			this.isActive = isActive;
			this.isBilling = isBilling;
			this.isBloodbank = isBloodbank;
			this.isBillingRequiredForRad = isBillingRequiredForRad;
			this.oldTestId = oldTestId;
			this.risBookingStartDate = risBookingStartDate;
		}

		public MasTest() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
	    
	    
	    

}
