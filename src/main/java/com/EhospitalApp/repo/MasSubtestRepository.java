package com.EhospitalApp.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.MasSubtest;
import com.EhospitalApp.models.MasSubtestId;

@Repository
public interface MasSubtestRepository extends JpaRepository<MasSubtest, MasSubtestId> {

	 Optional<MasSubtest> findByIdTestIdAndIdSubTestIdAndIdHospitalId(
	            Integer testId, Integer subTestId, Integer hospitalId);
	
	
	

}
