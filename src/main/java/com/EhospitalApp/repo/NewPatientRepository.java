package com.EhospitalApp.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.NewPatient;

@Repository
public interface NewPatientRepository extends JpaRepository<NewPatient, Long>{

	NewPatient findByMobileNo(String mobileNumber);
	
	

}
