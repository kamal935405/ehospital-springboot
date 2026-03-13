package com.EhospitalApp.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.dto.AdditionalAdmissionDataProjection;
import com.EhospitalApp.dto.PatientDetailsProjection;
import com.EhospitalApp.dto.PatientSearchProjection;
import com.EhospitalApp.dto.PatientSearchResultDTO;
import com.EhospitalApp.dto.VisitedDeptProjection;
import com.EhospitalApp.models.PatientDetails;

@Repository
public interface PatientDetailsRepository extends JpaRepository<PatientDetails, Long> {
	
	List<PatientDetails> findByMobileNo(String mobileNo);

	PatientDetails findByRegNo(String uhid);

	Optional<PatientDetails> findByRegNoAndMobileNo(String regNo, String mobileNo);

	/*
	 * @Query(value = """ SELECT v.reg_no AS href, v.reg_no AS registration, CONCAT(
	 * COALESCE(p.p_fname, ''), ' ', COALESCE(p.p_mname, ''), ' ',
	 * COALESCE(p.p_lname, '') ) AS patient, d.dept_name AS department,
	 * c.clinic_name AS clinic, TO_CHAR(v.visit_date, 'dd/MM/yyyy') AS visitDate,
	 * v.p_mobile_no AS mobileNo, CONCAT( COALESCE(p.guardian_rel, ''), ' ',
	 * COALESCE(p.fathers_name, '') ) AS guardianDetails, v.dept_id AS deptid,
	 * v.clinic_id, v.unit_id, v.shift_id, v.room_id FROM patient_visit_detail v
	 * JOIN patient_detail p ON p.patient_id = v.patient_id JOIN mas_department d ON
	 * d.dept_id = v.dept_id LEFT JOIN mas_clinic c ON c.clinic_id = v.clinic_id
	 * WHERE v.reg_no = :regNo """, nativeQuery = true)
	 * List<PatientSearchProjection> searchPatientsByRegNo(@Param("regNo") String
	 * regNo);
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * @Query(value = """ SELECT v.reg_no AS href, v.reg_no AS registration, CONCAT(
	 * COALESCE(p.p_fname, ''), ' ', COALESCE(p.p_mname, ''), ' ',
	 * COALESCE(p.p_lname, '') ) AS patient, d.dept_name AS department,
	 * c.clinic_name AS clinic, TO_CHAR(v.visit_date, 'dd/MM/yyyy') AS visitDate,
	 * v.p_mobile_no AS mobileNo, CONCAT( COALESCE(p.guardian_rel, ''), ' ',
	 * COALESCE(p.fathers_name, '') ) AS guardianDetails, v.dept_id AS deptid,
	 * v.clinic_id, v.unit_id, v.shift_id, v.room_id FROM patient_visit_detail v
	 * JOIN patient_detail p ON p.patient_id = v.patient_id JOIN mas_department d ON
	 * d.dept_id = v.dept_id LEFT JOIN mas_clinic c ON c.clinic_id = v.clinic_id
	 * WHERE v.p_mobile_no = :mobileNo """, nativeQuery = true)
	 * List<PatientSearchProjection> searchPatientsByMobileNo(@Param("mobileNo")
	 * String mobileNo);
	 */

	
	
	
	
	@Query(value = """
		    WITH cast_info AS (
		        SELECT cast_id, cast_name FROM mas_cast
		    ),
		    race_info AS (
		        SELECT race_id, race_name FROM mas_race
		    ),
		    sub_cat_info AS (
		        SELECT p_sub_cat_id, p_sub_cat_name FROM mas_p_sub_catagory
		    ),
		    occupation_info AS (
		        SELECT occupation_id, description AS occupation FROM mas_occupation
		    ),
		    unit_info AS (
		        SELECT unit_id, hospitalid, COALESCE(unit_incharge, '') AS unit_incharge FROM mas_unit
		    ),
		    ipd_info AS (
		        SELECT reg_no, hospital_id, recommended_by AS unit_incharge_new, recomended_by_id,
		               TO_CHAR(admission_time, 'HH:MI am') AS adm_time, admission_date
		        FROM ipd_patient_admission_detail
		        WHERE reg_no = :regNo AND hospital_id = :hospitalId AND release_date IS NULL
		    )
		    SELECT pd.reg_no,
		           pd.patient_id,
		           COALESCE(p_fname, '') AS p_fname,
		           COALESCE(p_mname, '') AS p_mname,
		           COALESCE(p_lname, '') AS p_lname,
		           UPPER(COALESCE(p_initial, '') || ' ' || COALESCE(p_fname, '') || ' ' ||
		                 COALESCE(p_mname, '') || ' ' || COALESCE(p_lname, '')) AS complete_name,
		           p_address,
		           SUBSTR(get_gender_name(p_sex), 1, 1) AS gender,
		           TRIM(REGEXP_REPLACE(AGE(p_dob)::text,
		                               '\\s*\\d+\\s+hours?\\s+\\d+\\s+mins?\\s+\\d+\\.\\d+\\s+secs?', '',
		                               'g')) AS curr_p_age,
		           get_ward_name(pd.hospital_id, ward_id) AS ward_name,
		           COALESCE(pd.p_mobile_no, '') AS p_mobile_no,
		           email_addr,
		           phone_no_hm,
		           pd.p_sub_cat_id,
		           COALESCE(pd.casualty_no, '') AS casualty,
		           c.cast_name,
		           get_state_name(CAST(REGEXP_REPLACE(SPLIT_PART(p_address, '^', 4), '', '0') AS INT)) AS state_name,
		           sc.p_sub_cat_name AS sub_cat_name,
		           get_department_name(pd.hospital_id, admission_department) AS dept_name,
		           admission_department,
		           get_unit_name(pd.hospital_id, admission_unit) AS unit_name,
		           u.unit_incharge,
		           ip.unit_incharge_new,
		           get_employee_name(ip.recomended_by_id, pd.hospital_id) AS recommended_by_name,
		           ip.adm_time,
		           COALESCE(guardian_rel, '') AS guardian_rel,
		           COALESCE(fathers_name, '') AS fathers_name,
		           o.occupation,
		           TO_CHAR(ip.admission_date, 'dd/MM/yyyy') AS adm_date,
		           COALESCE(SPLIT_PART(present_address, '^', 1), ' ') AS pr_addr_part1,
		           COALESCE(SPLIT_PART(present_address, '^', 2), ' ') AS pr_addr_part2,
		           COALESCE(SPLIT_PART(present_address, '^', 3), ' ') AS pr_addr_city,
		           CASE
		               WHEN UPPER(get_state_name(CAST(REGEXP_REPLACE(SPLIT_PART(present_address, '^', 4), '', '0') AS INT))) = 'UNKNOWN'
		                   THEN ''
		               ELSE get_state_name(CAST(REGEXP_REPLACE(SPLIT_PART(present_address, '^', 4), '', '0') AS INT))
		           END AS pr_addr_state,
		           get_country_name_new(present_address) AS pr_addr_country,
		           COALESCE(SPLIT_PART(present_address, '^', 5), ' ') AS pr_addr_pin,
		           COALESCE(cghs_pension, '') AS cghs_pension,
		           cghs_pension_card_validity,
		           p_initial,
		           (
		               SELECT pvd.cghscardno
		               FROM patient_visit_detail pvd
		               WHERE pvd.reg_no = pd.reg_no AND pvd.hospital_id = pd.hospital_id
		               ORDER BY pvd.visit_date DESC
		               LIMIT 1
		           ) AS cghs_card_no,
		           (
		               SELECT COALESCE(get_IRCH_no(reg_no, hospital_id), '')
		               FROM patient_visit_detail pvd
		               WHERE pvd.reg_no = pd.reg_no AND pvd.hospital_id = pd.hospital_id
		               ORDER BY pvd.visit_date DESC
		               LIMIT 1
		           ) AS irchno
		    FROM patient_detail pd
		    LEFT JOIN cast_info c ON c.cast_id = pd.p_cast_id
		    LEFT JOIN race_info r ON r.race_id = pd.race_id
		    LEFT JOIN sub_cat_info sc ON sc.p_sub_cat_id = pd.p_sub_cat_id
		    LEFT JOIN occupation_info o ON o.occupation_id = COALESCE(pd.occupation, '0')::integer
		    LEFT JOIN unit_info u ON u.unit_id = pd.admission_unit AND u.hospitalid = pd.hospital_id
		    LEFT JOIN ipd_info ip ON ip.reg_no = pd.reg_no AND ip.hospital_id = pd.hospital_id
		    WHERE pd.hospital_id = :hospitalId AND pd.reg_no = :regNo
		    """, nativeQuery = true)
		Optional<PatientDetailsProjection> findPatientDetails(@Param("hospitalId") int hospitalId,
		                                                      @Param("regNo") String regNo);


	
	
	
	@Query(value = """
		    SELECT 
		        COALESCE(scheme_name,'') AS schemeName,
		        COALESCE(pm_jay_no,'') AS pmJayNo,
		        COALESCE(authorization_no,'') AS authorizationNo,
		        COALESCE(authorized_amount,'') AS authorizedAmount,
		        COALESCE(golden_card_no,'') AS goldenCardNo,
		        COALESCE(bill_receipt_no,'') AS billReceiptNo,
		        COALESCE(bill_receipt_amount,'') AS billReceiptAmount,
		        COALESCE(advance_recipt_no,'') AS advReceiptNo,
		        COALESCE(advance_amount,'') AS advReceiptAmount,
		        COALESCE(duration_of_stay,'') AS durationOfStay,
		        COALESCE(is_mlc,'') AS isMlc,
		        get_admission_type_name(COALESCE(admission_type,0), :hospitalId) AS admissionType,
		        COALESCE(recommended_by,'') AS recommendedBy,
		        COALESCE(is_deferred,'') AS isDeferred,
		        COALESCE(deferred_by,'') AS deferredBy,
		        COALESCE(exempted_type,'') AS exemptedType,
		        COALESCE(exempted_by,'') AS exemptedBy,
		        COALESCE(brought_by,'') AS broughtBy
		    FROM ipd_patient_admission_detail
		    WHERE hospital_id = :hospitalId
		      AND reg_no = :regNo
		      AND ipd_admission_id = :admissionId
		""", nativeQuery = true)
		Optional<AdditionalAdmissionDataProjection> findAdditionalAdmissionData(
		        @Param("hospitalId") int hospitalId,
		        @Param("regNo") String regNo,
		        @Param("admissionId") Long admissionId
		);
	
	
	 @Query(value = """
		        SELECT 
		            COUNT(*) as noOfVisit, 
		            p.dept_id as deptId, 
		            p.unit_id as unitId, 
		            p.clinic_id as clinicId, 
		            p.doctor_id as doctorId, 
		            p.hospital_id as hospitalId,
		            COALESCE(get_employee_name(p.doctor_id, p.hospital_id), '') as docName,
		            COALESCE(get_department_name(p.hospital_id, p.dept_id), 'NA') as deptName,
		            COALESCE(get_unit_name(p.hospital_id, p.unit_id), 'NA') as unitName,
		            COALESCE(get_clinic_name(p.hospital_id, p.clinic_id), 'NA') as clinicName
		        FROM patient_visit_detail p
		        WHERE p.hospital_id = :hospitalId AND p.reg_no = :regNo 
		        GROUP BY p.dept_id, p.unit_id, p.clinic_id, p.doctor_id, p.hospital_id
		        """, nativeQuery = true)
		    List<VisitedDeptProjection> findVisitedDepartments(@Param("hospitalId") Integer hospitalId, 
		                                                      @Param("regNo") String regNo);

	List<PatientDetails> findByNationalHealthIdNo(String healthId);

}
