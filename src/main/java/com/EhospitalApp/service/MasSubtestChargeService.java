package com.EhospitalApp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.EhospitalApp.dto.InvestigationChargeDTO;
import com.EhospitalApp.models.MasSubtest;
import com.EhospitalApp.models.MasSubtestCharge;
import com.EhospitalApp.models.MasSubtestId;
import com.EhospitalApp.models.MasTest;
import com.EhospitalApp.models.PatientDetails;
import com.EhospitalApp.models.TestId;
import com.EhospitalApp.repo.MasSubtestChargeRepository;
import com.EhospitalApp.repo.MasSubtestRepository;
import com.EhospitalApp.repo.MasTestRepository;
import com.EhospitalApp.repo.PatientDetailsRepository;

@Service
public class MasSubtestChargeService {

	private final MasSubtestChargeRepository chargeRepo;
	
	private final MasSubtestRepository masSubtestRepo;
	
	private final MasTestRepository masTestRepo;

	private final PatientDetailsRepository patientRepo;

    public MasSubtestChargeService(MasSubtestChargeRepository chargeRepo,
                                   PatientDetailsRepository patientRepo,
                                   MasSubtestRepository masSubtestRepo,
                                   MasTestRepository masTestRepo) {
        this.chargeRepo = chargeRepo;
        this.patientRepo = patientRepo;
        this.masSubtestRepo=masSubtestRepo;
        this.masTestRepo=masTestRepo;
    }

	

	public InvestigationChargeDTO getSubtestCharge(String regNo, Integer testId, Integer subTestId) {
		
		PatientDetails patient = patientRepo.findById(Long.parseLong(regNo))
				.orElseThrow(() -> new RuntimeException("Patient not found"));

		MasSubtestCharge charge =
	            chargeRepo.getCharge(testId, subTestId, patient.getCategoryId(), patient.getSubCategoryId())
	                    .stream()
	                    .findFirst()
	                    .orElse(null);
		
		
		String testName = masTestRepo
		        .findById(new TestId(testId, 4))
		        .map(MasTest::getTestName)
		        .orElse(null);
		
	    String subTestName = masSubtestRepo.findById(
	            new MasSubtestId(testId, subTestId,4))
	            .map(MasSubtest::getSubTestName)
	            .orElse(null);

	    Double chargeAmount = charge != null ? charge.getSubTestCharge() : 0.0;

	    return new InvestigationChargeDTO(testName, subTestName, chargeAmount);
	
	}
}
