package com.EhospitalApp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.LabReportDetails;

@Repository
public interface LabReportMainRepository extends JpaRepository<LabReportDetails, Long> {

	/*
	 * List<com.EhospitalApp.lab.models.LabReportDetails>
	 * findTop50ByUhidAndHospitalIdOrderByVerifyTimeDesc(String regNo, int i);
	 */

	@Query(
		    value = "SELECT " +
		            "uhid, daily_sample_no_str, sample_no, sample_year, report_id, report_year, " +
		            "lab_id, sub_centre_id, report_str, is_annalizer, hospital_id, " +
		            "to_char(sample_collection_date,'dd-mm-yyyy hh:mm AM') AS sample_collection_date, " +
		            "lab_name, lab_report_data, pdf_report_done, verify_time, " +
		            "p_mobile_no, entry_time " +
		            "FROM laboratory.lab_report_details " +
		            "WHERE uhid = :uhid AND hospital_id = :hospitalId " +
		            "ORDER BY verify_time DESC LIMIT 50",
		    nativeQuery = true
		)
		List<Object[]> getTop50Reports(
		        @Param("uhid") String uhid,
		        @Param("hospitalId") Integer hospitalId
		);




}
