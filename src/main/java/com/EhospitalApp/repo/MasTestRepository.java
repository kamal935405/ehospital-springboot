package com.EhospitalApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.MasTest;
import com.EhospitalApp.models.TestId;

@Repository
public interface MasTestRepository extends JpaRepository<MasTest, TestId>{
	
	
	

}
