package com.EhospitalApp.medicine.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.EhospitalApp.medicine.models.PatientPrescriptionFinal;

@Repository
@Transactional(transactionManager = "medicineTransactionManager")
public interface PatientPrescriptionFinalRepository extends JpaRepository<PatientPrescriptionFinal, Integer> {

	/*
	 * @Query("SELECT DISTINCT p FROM PatientPrescriptionFinal p " +
	 * "LEFT JOIN FETCH p.medicinesNew " + "LEFT JOIN FETCH p.investigation " +
	 * "WHERE p.patientIdUHID = :patientIdUHID") List<PatientPrescriptionFinal>
	 * findByPatientIdUHIDWithDetails(@Param("patientIdUHID") String patientIdUHID);
	 */
	
	
	/*
	 * @Query("SELECT DISTINCT p FROM PatientPrescriptionFinal p " +
	 * "LEFT JOIN FETCH p.medicinesNew " + "LEFT JOIN FETCH p.investigation " +
	 * "WHERE p.patientIdUHID = :patientIdUHID") List<PatientPrescriptionFinal>
	 * findByPatientIdUHIDWithDetails(@Param("patientIdUHID") String patientIdUHID);
	 */
	
	
	
	/* @Query(value = "SELECT * FROM patient_prescription_final WHERE \"patient_id_UHID\" = :patientIdUHID", 
	           nativeQuery = true)
	 List<PatientPrescriptionFinal> findByPatientIdUHIDWithDetails(@Param("patientIdUHID") String patientIdUHID);*/

}
