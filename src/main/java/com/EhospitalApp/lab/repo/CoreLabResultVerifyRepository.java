package com.EhospitalApp.lab.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.EhospitalApp.lab.models.CoreLabResultVerify;

@Repository
@Transactional(transactionManager = "labTransactionManager")
public interface CoreLabResultVerifyRepository extends JpaRepository<CoreLabResultVerify, Long> {

	List<CoreLabResultVerify> findByUhidAndHospitalId(String uhid, int hospitalId);

}
