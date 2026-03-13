package com.EhospitalApp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.EhospitalApp.models.WardAdmission;

public interface PatientDischargeRepository extends JpaRepository<WardAdmission, Long> {

	List<WardAdmission> findByHospitalIdAndRegNoAndReleaseDateIsNotNullAndReleaseCauseNotOrderByReleaseDateDesc(
			Integer hospitalId, String regNo, String excludedReleaseCause);

}
