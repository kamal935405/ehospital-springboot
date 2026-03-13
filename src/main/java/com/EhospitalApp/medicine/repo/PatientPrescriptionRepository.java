package com.EhospitalApp.medicine.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.EhospitalApp.medicine.models.PatientPrescriptionFinal;

@Repository
@Transactional(transactionManager = "medicineTransactionManager")
public interface PatientPrescriptionRepository extends JpaRepository<PatientPrescriptionFinal, Integer> {

	@Query("""
			    SELECT DISTINCT p
			    FROM PatientPrescriptionFinal p
			    LEFT JOIN FETCH p.medicinesNew
			    LEFT JOIN FETCH p.investigation
			    WHERE p.patientIdUHID = :uhid
			""")
	List<PatientPrescriptionFinal> findByPatientIdUHIDWithDetails(@Param("uhid") String uhid);

	Optional<PatientPrescriptionFinal> findByIdAndPatientIdUHID(Integer id, String patientIdUHID);

}
