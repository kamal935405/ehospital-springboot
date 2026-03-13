package com.EhospitalApp.lab.repo;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.EhospitalApp.lab.models.CoreLabResultDetailsVerify;
import com.EhospitalApp.lab.models.CoreLabResultDetailsVerifyId;

@Repository
@Transactional(transactionManager = "labTransactionManager")
public interface CoreLabResultDetailsVerifyRepository extends JpaRepository<CoreLabResultDetailsVerify, CoreLabResultDetailsVerifyId> {

	List<CoreLabResultDetailsVerify> findByIdUhidAndIdSampleQualitySlnoAndIdSampleQualitySlYear(String uhid,
			BigDecimal sampleQualitySlno, Integer sampleQualitySlYear);

}
