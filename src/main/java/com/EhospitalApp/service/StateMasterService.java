package com.EhospitalApp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.EhospitalApp.models.StateMaster;
import com.EhospitalApp.repo.StateMasterRepository;

@Service
public class StateMasterService {

	private final StateMasterRepository repository;

	public StateMasterService(StateMasterRepository repository) {
		this.repository = repository;
	}

	public List<StateMaster> getAllStates() {
		return repository.findAll();
	}

}
