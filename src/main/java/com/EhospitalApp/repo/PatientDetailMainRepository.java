package com.EhospitalApp.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.PatientDetailMain;

@Repository
public interface PatientDetailMainRepository extends JpaRepository<PatientDetailMain, Long> {

	@Query("SELECT p FROM PatientDetailMain p " + "WHERE p.regNo = :regNo AND p.pMobileNo = :pMobileNo")
	List<PatientDetailMain> findByRegNoAndPMobileNo(@Param("regNo") String regNo, @Param("pMobileNo") String pMobileNo);
	
	
	@Query(value = "SELECT * FROM \"patient detail\" WHERE reg_no = :regNo AND p_mobile_no = :pMobileNo LIMIT 1", nativeQuery = true)
	List<PatientDetailMain> findByRegNoAndPMobileNoNative(@Param("regNo") String regNo, @Param("pMobileNo") String pMobileNo);


}
