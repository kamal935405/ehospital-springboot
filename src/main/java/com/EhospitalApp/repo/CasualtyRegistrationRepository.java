package com.EhospitalApp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.CasualtyRegistration;
import com.EhospitalApp.models.CasualtyRegistrationId;


@Repository
public interface CasualtyRegistrationRepository extends JpaRepository<CasualtyRegistration, CasualtyRegistrationId>{

	List<CasualtyRegistration> findByRegNoOrderByRegDateDescRegTimeDesc(String regNo);


}
