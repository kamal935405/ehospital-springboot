package com.EhospitalApp.repo;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.EhospitalApp.models.LabObservationEntryMain;

@Repository
@Transactional(transactionManager = "primaryTransactionManager")
public interface LabObservationEntryEhospitalMainRepository extends JpaRepository<LabObservationEntryMain, BigDecimal> {

	List<LabObservationEntryMain> findByRegNoOrderByReportYearDescReportIdDesc(String regNo);

	@Query(value = "SELECT slno, sl_year, reg_no, pname, age, psex_id, psex, patient_id, template_used, is_descriptive_template, template_sl_no, template_caption, descriptive_contents, "
	        + "subtest_result, subtest_result_unit, normal_lower_range, normal_upper_range, daily_sampleno, daily_sampleno_str, sample_no, sample_year, sample_type_desc, unit_name, unit_incharge, department, "
	        + "to_char(reg_date, 'DD/MM/YYYY HH:MI PM') AS preg_date, p_address, lab_name, to_char(sample_collection_datetime, 'DD/MM/YYYY HH:MI PM') AS sampleDateTime, "
	        + "to_char(sample_collection_datetime, 'DD/MM/YYYY') AS sampleDate, test_id, sub_test_id, test_name, sub_test_name, verification_comment, ismicrobiology, to_char(ent_date,'DD/MM/YYYY') AS entrydate, ent_date, "
	        + "order_by_name, to_char(requi_date,'DD/MM/YYYY') AS requi_date, to_char(verify_date,'DD/MM/YYYY HH:MI AM') AS report_genarated_date, lab_reference_no, p_file_position, "
	        + "laboratory.get_mas_lab_centres_name(lab_centre_id, :hospitalId) AS lab_sub_centre, lab_centre_id, to_char(sample_received_time,'DD/MM/YYYY HH:MI PM') AS sample_received_time, "
	        + "laboratory.get_mas_sample_collection_centres_name(collection_centre_id, :hospitalId) AS collection_center, sample_comment, display_col_name_micro_bio_type2, display_antibiotics_name_micro_bio_type2, "
	        + "get_emp_user_name(cast(verifyby as integer), :hospitalId) as verifiedBy, get_user_name(cast(verifyby as integer), :hospitalId) as verifiedByUser, "
	        + "get_emp_user_name(cast(ent_user as integer), :hospitalId) as entryBy, level1_doct_id, level1_doct_comment, level2_doct_comment, level2_doct_id, remarks, ward_name, "
	        + "to_char(final_verify_date_time,'DD/MM/YYYY HH:MI AM') AS final_verify_date_time, process_step_id, ipd_admission_id, verify_yn, bed_no, requi_comments, verify_doctor, verifyby, verify_doctor_emp_id, "
	        + "reference_range_to_display, laboratory.get_over_all_comment(report_id, report_year, daily_sampleno_str, :hospitalId) AS over_all_comment, obs_indicator, lab_id, review_require, review_done, srf_id, revision_id "
	        + "FROM lab_observation_entry_main "
	        + "WHERE report_id = :reportId AND report_year = :reportYear AND is_confidential <> 'Y' AND hospital_id = :hospitalId "
	        + "ORDER BY template_used DESC, slno, sl_year, template_sl_no ASC, revision_id DESC", nativeQuery = true)
	List<Object[]> fetchObservationDetails(@Param("reportId") BigDecimal reportId,
	        @Param("reportYear") int reportYear, @Param("hospitalId") int hospitalId);

	

	

}
