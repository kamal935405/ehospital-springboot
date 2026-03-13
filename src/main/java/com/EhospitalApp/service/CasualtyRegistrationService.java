package com.EhospitalApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EhospitalApp.models.CasualtyRegistration;
import com.EhospitalApp.repo.CasualtyRegistrationRepository;

@Service
public class CasualtyRegistrationService {

	@Autowired
	private CasualtyRegistrationRepository repository;

	public List<CasualtyRegistration> getPatientByRegNo(String regNo) {
		return repository.findByRegNoOrderByRegDateDescRegTimeDesc(regNo);
	}

}
