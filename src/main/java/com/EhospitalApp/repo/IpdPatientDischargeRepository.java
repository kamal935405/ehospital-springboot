package com.EhospitalApp.repo;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.EhospitalApp.models.IpdPatientDischargeDetail;
import com.EhospitalApp.models.IpdPatientDischargeInterfaceDto;

public interface IpdPatientDischargeRepository extends JpaRepository<IpdPatientDischargeDetail, Long>{
	
	
	@Query(value = """
		    SELECT 
		        TO_CHAR(d.dis_date, 'dd/MM/yyyy') AS disDate,
		        d.disease,
		        d.treatment_given AS treatmentGiven,
		        d.patient_cond_on_discharge AS patientCondOnDischarge,
		        d.icd,
		        d.dis_time AS disTime,
		        d.dis_mo_name AS disMoName,
		        TO_CHAR(d.opd_next_visit_date, 'dd/MM/yyyy') AS opdNextVisitDate,
		        TO_CHAR(d.opd_next_visit_date, 'HH12:MI:SS AM') AS opdNextVisitTime,
		        TO_CHAR(d.spl_clinic_next_visit_date, 'dd/MM/yyyy') AS splClinicNextVisitDate,
		        TO_CHAR(d.spl_clinic_next_visit_date, 'HH12:MI:SS AM') AS splClinicNextVisitTime,
		        d.advice_on_discharge AS adviceOnDischarge,
		        r.releasedescription,
		        e.patient_indications AS patientIndications,
		        e.patient_clinical_history AS patientClinicalHistory,
		        e.patient_investigations AS patientInvestigations,
		        e.bondsigned
		    FROM ipd_patient_discharge_detail d
		    LEFT JOIN ipd_patient_discharge_extra_details e 
		        ON d.ipd_admission_id = e.ipd_admission_id AND d.reg_no = e.reg_no
		    LEFT JOIN mas_releasecode r 
		        ON r.releasecode = e.releasecode
		    WHERE d.ipd_admission_id = :admId AND d.reg_no = :regNo
		""", nativeQuery = true)
		Optional<IpdPatientDischargeInterfaceDto> findPatientDischargeDetails(
		        @Param("admId") BigDecimal ipdAdmidDecimal,
		        @Param("regNo") String regNo);

	


}
