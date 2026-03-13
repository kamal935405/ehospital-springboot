package com.EhospitalApp.lab.repo;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.dto.AnalyzerReportProjection;
import com.EhospitalApp.lab.models.LabObservationEntryMain;

import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional(transactionManager = "labTransactionManager")
public interface LabObservationEntryMainRepository extends JpaRepository<LabObservationEntryMain, BigDecimal> {

	

	@Query(value = """
			SELECT
			    LQS.reg_no AS uhid,
			    LQS.patient_name AS patientName,
			    LQS.sex AS sex,
			    LQS.daily_sampleno_str AS sampleNo,
			    split_part(LQS.test_subtest_details,'_',6) AS specimen,
			    to_char(LQS.verified_date_time, 'DD/MM/YYYY HH:MI am') AS verifiedTime,
			    to_char(reg_date, 'DD/MM/YYYY HH:MI PM') AS regDate,
			    dept_name AS deptName,
			    unit_name AS unitName,
			    unit_incharge AS unitIncharge,
			    to_char(collection_date_time,'DD/MM/YYYY HH:MI PM')  AS sampleCollectionDatetime,
			    to_char( entry_time,'DD/MM/YYYY HH:MI PM')  AS sampleReceiveDateTime,
			    lab_name AS labName,
			    order_by_name AS recomandedDoct,
			    laboratory.get_mas_lab_centres_name(LQS.lab_centre_id, LQS.hospital_id) AS labCentreName,
			    LQS.ward_name AS wardName,
			    LQS.lab_reference_no AS labReferenceNo,
			    observation,
			    result_val AS resultVal,
			    result_unit AS resultUnit,
			    result_method AS resultMethod,
			    normal_range AS normalRange,
			    comment,
			    overall_comment AS overallComment,
			    LRDV.test_id AS testId,
			    LRDV.sub_test_id AS subTestId,
			    LRDV.is_edit AS isEdit,
			    LRDV.last_edited_by_name AS lastEditedByName,
			    LRDV.verified_by_name AS verifiedByName,
			    LQS.lab_centre_id AS labCentreId,
			    LQS.p_age AS pAge,
			    LRDV.package_test_id AS pkgTestId,
			    LRDV.package_sub_test_id AS pkgSubTestId,
			    LRDV.package_test_name AS pkgName,
			    LRDV.display_normal_range AS displayNormalRange
			FROM laboratory.lab_qualified_sample AS LQS
			JOIN laboratory.lab_result_details_verify AS LRDV
			  ON LQS.sample_quality_slno=LRDV.sample_quality_slno
			 AND LQS.sample_quality_sl_year=LRDV.sample_quality_sl_year
			 AND LQS.hospital_id=LRDV.hospital_id
			JOIN config.sub_test_display_order AS STDO
			  ON LRDV.test_id=STDO.test_id
			 AND LRDV.sub_test_id=STDO.sub_test_id
			 AND LRDV.hospital_id=STDO.hospital_id
			WHERE LQS.sample_quality_slno = :slno
			  AND LQS.sample_quality_sl_year = :slyear
			  AND LQS.hospital_id = :hospitalId
			ORDER BY LRDV.package_test_id, LRDV.package_sub_test_id, LRDV.lab_result_details_id ASC
			""", nativeQuery = true)
	List<AnalyzerReportProjection> getRecordDetailsForReport(@Param("slno") BigDecimal sampleQualitySlno,
			@Param("slyear") int sampleQualitySlYear, @Param("hospitalId") int hospitalId);

}
