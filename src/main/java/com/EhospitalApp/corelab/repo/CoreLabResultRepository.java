package com.EhospitalApp.corelab.repo;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.EhospitalApp.corelab.models.CoreLabResult;

@Repository
@Transactional(transactionManager = "corelabTransactionManager")
public interface CoreLabResultRepository extends JpaRepository<CoreLabResult, Long>{
	
	@Query("SELECT c.pdfFile FROM CoreLabResult c WHERE c.sampleQualitySlno = :slno AND c.sampleQualitySlYear = :year AND c.hospitalId = :hospitalId")
    Optional<String> findReportPdfFile(
        @Param("slno") BigDecimal sampleQualitySlno,
        @Param("year") Integer sampleQualitySlYear,
        @Param("hospitalId") Integer hospitalId
    );
	

}
