package com.EhospitalApp.repo;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.EhospitalApp.models.PatientVisitDetail;

public interface PatientVisitDetailRepository extends JpaRepository<PatientVisitDetail, Long> {

	@Query("SELECT p.deptRegNo FROM PatientVisitDetail p WHERE p.regNo = :regNo AND p.hospitalId = :hospitalId ORDER BY p.visitDate DESC")
	List<BigDecimal> findDeptNoByRegNoAndHospitalIdOrderByVisitDateDesc(@Param("regNo") String regNo, @Param("hospitalId") int hospitalId);


}
