package com.EhospitalApp.service;


import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EhospitalApp.models.IpdPatientDischargeDetail;
import com.EhospitalApp.models.IpdPatientDischargeDetailId;
import com.EhospitalApp.repo.IpdPatientDischargeDetailRepository;

@Service
public class IpdPatientDischargeDetailService {

    private final IpdPatientDischargeDetailRepository repository;

    @Autowired
    public IpdPatientDischargeDetailService(IpdPatientDischargeDetailRepository repository) {
        this.repository = repository;
    }

    public Optional<IpdPatientDischargeDetail> findById(Integer hospitalId, BigDecimal ipdAdmissionId, String regNo) {
        IpdPatientDischargeDetailId id = new IpdPatientDischargeDetailId();
        id.setHospitalId(hospitalId);
        id.setIpdAdmissionId(ipdAdmissionId);
        id.setRegNo(regNo);
        return repository.findById(id);
    }

  

    public List<Object[]> getDischargeDetails(String regNo, BigDecimal admId, Integer hospitalId) {
        return repository.findDischargeDetailsByRegNoAndAdmissionId(regNo, admId, hospitalId);
    }
    
    

	public JSONObject getDischargeSummaryNewPdf(String uhid, int admissionId) {

		String jsonString = repository.getDischargeSummarySlip(4, uhid, admissionId, 1);

		if (jsonString == null) {
			return new JSONObject(); 
		}

		return new JSONObject(jsonString);
	}
}
