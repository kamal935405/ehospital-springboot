package com.EhospitalApp.lab.repo;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.EhospitalApp.dto.AnalyzerReportProjection;
import com.EhospitalApp.lab.models.LabReportDetails;
import com.EhospitalApp.lab.models.LabReportDetailsId;


@Repository
@Transactional(transactionManager = "labTransactionManager")
public interface LabReportDetailsRepository extends JpaRepository<LabReportDetails, LabReportDetailsId>{
	

    Optional<LabReportDetails> findByIdReportIdAndIdReportYearAndIdUhidAndIdHospitalId(
        Long reportId, Integer reportYear, String uhid, Integer hospitalId
    );
    
    
    
	@Query(value = "SELECT " + "LQS.reg_no AS uhid, " + "LQS.patient_name, " + "LQS.sex AS p_sex, " + "LQS.p_age, "
			+ "LQS.daily_sampleno_str AS sample_no, " + "split_part(LQS.test_subtest_details,'_',6) AS spacimen, "
			+ "to_char(LQS.verified_date_time, 'DD/MM/YYYY HH:MI am') AS verified_time, "
			+ "laboratory.get_mas_lab_centres_name(LQS.lab_centre_id, LQS.hospital_id) AS lab_centre_name, "
			+ "LQS.ward_name, " + "LQS.lab_reference_no, " + "LRDV.observation, " + "LRDV.result_val, "
			+ "LRDV.result_unit, " + "LRDV.result_method, " + "LRDV.normal_range, " + "LRDV.comment, "
			+ "LRDV.test_id, " + "LRDV.sub_test_id, " + "LRDV.is_edit, "
			+ "LRDV.last_edited_by_name, " + "LRDV.verified_by_name, " + "LQS.lab_centre_id, "
			+ "to_char(LQS.reg_date, 'DD/MM/YYYY HH:MI PM') AS reg_date, " + "LQS.dept_name, " + "LQS.unit_name, "
			+ "LQS.unit_incharge, "
			+ "to_char(LQS.collection_date_time, 'DD/MM/YYYY HH:MI PM') AS sample_collection_datetime, "
			+ "to_char(LQS.entry_time, 'DD/MM/YYYY HH:MI PM') AS sample_receive_date_time, " + "LQS.lab_name, "
			+ "LQS.order_by_name AS recomanded_doct, " + "LRDV.package_test_id AS pkg_test_id, "
			+ "LRDV.package_sub_test_id AS pkg_sub_test_id, " + "LRDV.package_test_name AS pkg_name, "
			+ "LRDV.display_normal_range " + "FROM laboratory.lab_qualified_sample LQS "
			+ "JOIN laboratory.lab_result_details_verify LRDV ON LQS.sample_quality_slno = LRDV.sample_quality_slno AND LQS.sample_quality_sl_year = LRDV.sample_quality_sl_year AND LQS.hospital_id = LRDV.hospital_id "
			+ "JOIN config.sub_test_display_order STDO ON LRDV.test_id = STDO.test_id AND LRDV.sub_test_id = STDO.sub_test_id AND LRDV.hospital_id = STDO.hospital_id "
			+ "WHERE LQS.sample_quality_slno = :sampleQualitySlno "
			+ "AND LQS.sample_quality_sl_year = :sampleQualitySlYear " + "AND LQS.hospital_id = :hospitalId "
			+ "ORDER BY LRDV.package_test_id, LRDV.package_sub_test_id, LRDV.lab_result_details_id ASC", nativeQuery = true)
	List<AnalyzerReportProjection> getAnalyzerReportDetails(@Param("sampleQualitySlno") BigDecimal sampleQualitySlno,
			@Param("sampleQualitySlYear") int sampleQualitySlYear, @Param("hospitalId") int hospitalId);

}
