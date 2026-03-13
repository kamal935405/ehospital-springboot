package com.EhospitalApp.radiology.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.EhospitalApp.radiology.models.DiagnosticReportRadiology;


@Repository
@Transactional(transactionManager = "radiologyTransactionManager")
public interface DiagnosticReportRadiologyRepo extends JpaRepository<DiagnosticReportRadiology, Long>, JpaSpecificationExecutor<DiagnosticReportRadiology> {

	Optional<DiagnosticReportRadiology> findTop1ByHospitalIdAndReportIdOrderByIdDesc(Integer hospitalId,
			Integer reportId);

	Optional<DiagnosticReportRadiology> findTop1ByHospitalIdAndAccNoOrderByIdDesc(Integer hospitalId, Integer accNo);

	/*
	 * @Query("SELECT d.reportStr FROM DiagnosticReportRadiology d WHERE d.hospitalId = :hospitalId AND d.reportId = :reportId ORDER BY d.id DESC"
	 * ) Optional<String>
	 * findTopReportStrByHospitalIdAndReportId(@Param("hospitalId") Integer
	 * hospitalId,
	 * 
	 * @Param("reportId") Integer reportId);
	 * 
	 * @Query("SELECT d.reportStr FROM DiagnosticReportRadiology d WHERE d.hospitalId = :hospitalId AND d.accNo = :accNo ORDER BY d.id DESC"
	 * ) Optional<String> findTopReportStrByHospitalIdAndAccNo(@Param("hospitalId")
	 * Integer hospitalId,
	 * 
	 * @Param("accNo") Integer accNo);
	 */

	
	
	@Query("""
		    SELECT d.reportStr
		    FROM DiagnosticReportRadiology d
		    WHERE d.hospitalId = :hospitalId
		      AND d.reportId = :reportId
		      AND d.entryTime = (
		          SELECT MAX(d2.entryTime)
		          FROM DiagnosticReportRadiology d2
		          WHERE d2.hospitalId = d.hospitalId
		            AND d2.reportId = d.reportId
		      )
		""")
		Optional<String> findTopReportStrByHospitalIdAndReportId(
		        @Param("hospitalId") Integer hospitalId,
		        @Param("reportId") Integer reportId);

	
	@Query("""
		    SELECT d.reportStr
		    FROM DiagnosticReportRadiology d
		    WHERE d.hospitalId = :hospitalId
		      AND d.accNo = :accNo
		      AND d.entryTime = (
		          SELECT MAX(d2.entryTime)
		          FROM DiagnosticReportRadiology d2
		          WHERE d2.hospitalId = d.hospitalId
		            AND d2.accNo = d.accNo
		      )
		""")
		Optional<String> findTopReportStrByHospitalIdAndAccNo(
		        @Param("hospitalId") Integer hospitalId,
		        @Param("accNo") Integer accNo);

	
	
}
