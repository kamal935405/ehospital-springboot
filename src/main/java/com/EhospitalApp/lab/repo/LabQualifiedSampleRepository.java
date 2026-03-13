package com.EhospitalApp.lab.repo;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.EhospitalApp.dto.LabSampleHeaderProjection;
import com.EhospitalApp.lab.models.LabQualifiedSample;


@Repository
@Transactional(transactionManager = "labTransactionManager")
public interface LabQualifiedSampleRepository extends JpaRepository<LabQualifiedSample, Long>{
	
	List<LabQualifiedSample> findByRegNoAndHospitalIdAndIsVerified(String regNo, int hospitalId, int isVerified);

	 @Query(value = """
		        SELECT
		            sample_no AS sampleNo,
		            sample_year AS sampleYear,
		            daily_sampleno_str AS dailySamplenoStr,
		            status,
		            lab_centre_id AS labCentreId,
		            laboratory.get_mas_lab_centres_name(lab_centre_id, hospital_id) AS labCentreName,
		            to_char(entry_time,'DD/MM/YYYY HH:MI PM') AS receiveTime,
		            entry_user AS entryUser,
		            reg_no AS regNo,
		            patient_id AS patientId,
		            patient_name AS patientName,
		            p_address AS pAddress,
		            sex,
		            dept_id AS deptId,
		            dept_name AS deptName,
		            ward_id AS wardId,
		            ward_name AS wardName,
		            unit_id AS unitId,
		            unit_name AS unitName,
		            unit_incharge AS unitIncharge,
		            is_shared AS isShared,
		            p_contactdetails AS pContactdetails,
		            p_file_position AS pFilePosition,
		            mrd_no AS mrdNo,
		            to_char((split_part(requi_date,'~',1)::timestamp), 'DD/MM/YYYY HH:MI PM') AS orderDate,
		            order_by_name AS orderByName,
		            lab_name AS labName,
		            lab_id AS labId,
		            lab_reference_no AS labReferenceNo,
		            p_dob AS pDob,
		            srf_id AS srfId
		        FROM laboratory.lab_qualified_sample
		        WHERE sample_quality_slno = :slno
		          AND sample_quality_sl_year = :year
		          AND reg_no = :regNo
		          AND daily_sampleno_str = :sampleNo
		          AND hospital_id = :hospitalId
		        LIMIT 1
		        """, nativeQuery = true)
		    Optional<LabSampleHeaderProjection> findSampleHeader(
		            @Param("slno") BigDecimal slno,
		            @Param("year") Integer year,
		            @Param("regNo") String regNo,
		            @Param("sampleNo") String sampleNo,
		            @Param("hospitalId") Integer hospitalId
		    );

}
