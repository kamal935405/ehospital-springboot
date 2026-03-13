package com.EhospitalApp.service;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EhospitalApp.dto.PatientDischargeDTO;
import com.EhospitalApp.models.IpdPatientAdmissionDetail;
import com.EhospitalApp.models.MasWard;
import com.EhospitalApp.models.PatientDetails;
import com.EhospitalApp.models.WardAdmission;
import com.EhospitalApp.repo.MasWardRepository;
import com.EhospitalApp.repo.PatientDetailsRepository;
import com.EhospitalApp.repo.PatientDischargeRepository;

@Service
public class PatientDischargeService {

	private final PatientDischargeRepository repository;
	
	
	private final PatientDetailsRepository patientDetailsRepository;

	@Autowired
	private MasWardRepository masWardRepository;

	public PatientDischargeService(PatientDischargeRepository repository,PatientDetailsRepository patientDetailsRepository) {
		this.repository = repository;
		this.patientDetailsRepository=patientDetailsRepository;
	}

	public List<PatientDischargeDTO> getDischargedPatients(Integer hospitalId, String regNo) {
		List<WardAdmission> admissions = repository
				.findByHospitalIdAndRegNoAndReleaseDateIsNotNullAndReleaseCauseNotOrderByReleaseDateDesc(hospitalId,
						regNo, "T");
		return admissions.stream().map(this::mapToDTO).collect(Collectors.toList());
	}

	private PatientDischargeDTO mapToDTO(WardAdmission wa) {
		IpdPatientAdmissionDetail ipad = wa.getIpdPatientAdmissionDetail();
		PatientDetails pd = (ipad != null) ? ipad.getPatientDetail() : null;

		String name = "";
		if (pd != null) {
			String initial = nonNull(pd.getInitial());
			String firstName = nonNull(pd.getFirstName());
			String middleName = nonNull(pd.getMiddleName());
			String lastName = nonNull(pd.getLastName());
			name = String.join(" ", initial, firstName, middleName, lastName).trim().replaceAll(" +", " ")
					.toUpperCase();
		}

		String gender = pd != null ? getGenderName(pd.getGender()) : "";

		String age = "";
		if (pd != null && pd.getDob() != null) {
			LocalDate dob = new java.sql.Date(pd.getDob().getTime()).toLocalDate();
			Period p = Period.between(dob, LocalDate.now());
			age = p.getYears() + "y " + p.getMonths() + "m " + p.getDays() + "d";
		}

		String mobileNo = pd != null ? nonNull(pd.getMobileNo()) : "";

		// Use these lines as requested:
		String wardName = getWardName(wa.getHospitalId(), wa.getWardId());
		 //String healthId = (ipad != null && ipad.getHealthId() != null) ?
		 //ipad.getHealthId() : "";
		// String healthIdNo = (ipad != null && ipad.getHealthIdNo() != null) ?
		// ipad.getHealthIdNo() : "";

		String admDate = (ipad != null && ipad.getAdmissionDate() != null)
				? ipad.getAdmissionDate().toLocalDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
				: "";

		String releaseDate = wa.getReleaseDate() != null
				? wa.getReleaseDate().toLocalDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
				: "";

		return new PatientDischargeDTO(wa.getIpdAdmissionId(), wa.getRegNo(), wa.getWardId(), wardName, null, null,
				gender, mobileNo, name, admDate, age, releaseDate);
	}

	private String getWardName(Integer hospitalId, Integer wardId) {
		MasWard ward = masWardRepository.findByHospitalIdAndWardId(hospitalId, java.math.BigDecimal.valueOf(wardId));
		return (ward != null && ward.getWardName() != null) ? ward.getWardName() : "";
	}

	private String getGenderName(Integer genderCode) {
		if (genderCode == null)
			return "";
		switch (genderCode) {
		case 1:
			return "Male";
		case 2:
			return "Female";
		default:
			return "Other";
		}
	}

	private String nonNull(String s) {
		return s == null ? "" : s;
	}

	public PatientDetails getPatientDetailByUhid(String uhid) {
		return patientDetailsRepository.findByRegNo(uhid);
	}
	
}
