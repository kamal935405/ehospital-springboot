package com.EhospitalApp.repo;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.dto.AdmWardProjection;
import com.EhospitalApp.dto.AdmissionDataProjection;
import com.EhospitalApp.models.IpdPatientBasicDetail;

import com.EhospitalApp.models.IpdPatientBasicDetailInterfaceDto;
import com.EhospitalApp.models.IpdPatientDischargeInterfaceDto;


@Repository
public interface IpdPatientBasicDetailRepository extends JpaRepository<IpdPatientBasicDetail, Long> {

	@Query(value = "SELECT ipd.guardian_name AS guardianName, "
	        + "ipd.guardian_relation AS guardianRelation, "
	        + "ipd.age_yy AS ageYy, ipd.age_month AS ageMonth, ipd.age_day AS ageDay, ipd.age_hour AS ageHour, "
	        + "ipd.marital_status AS maritalStatus, ipd.occupation AS occupation, ipd.birth_date AS birthDate, "
	        + "ipd.cast_id AS castId, ipd.race_id AS raceId, ipd.pat_address AS patAddress, "
	        + "ipd.pat_locality AS patLocality, ipd.pat_city AS patCity, ipd.pat_po AS patPo, "
	        + "ipd.pat_pin AS patPin, ipd.pat_district AS patDistrict, ipd.pat_police AS patPolice, "
	        + "ipd.pat_telephone AS patTelephone, ipd.relative_name AS relativeName, "
	        + "ipd.relative_addr AS relativeAddr, ipd.rel_telephone AS relTelephone, "
	        + "ipd.unknown_patient AS unknownPatient, "
	        + "pd.p_fname AS pfname, pd.p_mname AS pmname, pd.p_lname AS plname, pd.p_sex AS psex, "
	        + "pd.patient_id AS patientId, TO_CHAR(pd.p_dob,'dd/MM/yyyy') AS pdob, "
	        + "mc.cast_name AS castName, msex.sex_name AS sexName, mr.race_name AS raceName, "
	        + "ms.sname AS sname, pd.scode AS scode "
	        + "FROM ipd_patient_basic_detail ipd "
	        + "INNER JOIN patient_detail pd ON ipd.reg_no = pd.reg_no "
	        + "LEFT JOIN mas_cast mc ON ipd.cast_id = mc.cast_id "
	        + "LEFT JOIN mas_sex msex ON pd.p_sex = msex.sex_id "
	        + "LEFT JOIN mas_race mr ON ipd.race_id = mr.race_id "
	        + "LEFT JOIN mas_state ms ON ipd.pat_state = ms.scode "
	        + "WHERE ipd.reg_no = :regno AND ipd.ipd_admission_id = :ipdAdmid",
	        nativeQuery = true)
	Optional<IpdPatientBasicDetailInterfaceDto> findPatientBasicDetails(
	        @Param("regno") String regno,
	        @Param("ipdAdmid") BigDecimal ipdAdmid);
	
	
	@Query(value = """
		    SELECT 
		        TO_CHAR(d.dis_date, 'dd/MM/yyyy') AS disDate,
		        d.disease,
		        d.treatment_given AS treatmentGiven,
		        d.patient_cond_on_discharge AS patientCondOnDischarge,
		        d.icd,
		        d.dis_time AS disTime,
		        d.dis_mo_name AS disMoName,
		        TO_CHAR(d.opd_next_visit_date, 'dd/MM/yyyy') AS opdNextVisitDate,
		        TO_CHAR(d.opd_next_visit_date, 'HH12:MI:SS AM') AS opdNextVisitTime,
		        TO_CHAR(d.spl_clinic_next_visit_date, 'dd/MM/yyyy') AS splClinicNextVisitDate,
		        TO_CHAR(d.spl_clinic_next_visit_date, 'HH12:MI:SS AM') AS splClinicNextVisitTime,
		        d.advice_on_discharge AS adviceOnDischarge,
		        r.releasedescription,
		        e.patient_indications AS patientIndications,
		        e.patient_clinical_history AS patientClinicalHistory,
		        e.patient_investigations AS patientInvestigations,
		        e.bondsigned
		    FROM ipd_patient_discharge_detail d
		    LEFT JOIN ipd_patient_discharge_extra_details e 
		        ON d.ipd_admission_id = e.ipd_admission_id AND d.reg_no = e.reg_no
		    LEFT JOIN mas_releasecode r 
		        ON r.releasecode = e.releasecode
		    WHERE d.ipd_admission_id = :admId AND d.reg_no = :regNo
		""", nativeQuery = true)
		Optional<IpdPatientDischargeInterfaceDto> findPatientDischargeDetails(
		        @Param("admId") BigDecimal admId,
		        @Param("regNo") String regNo);

	

	
	@Query(value = """
	        SELECT hospital_id, reg_no, ipd_admission_id, guardian_name, guardian_relation,
	               age_yy, age_month, age_day, age_hour, marital_status, cast_id, occupation,
	               birth_date, pat_address, pat_locality, pat_city, pat_po, pat_pin, pat_district,
	               pat_state, pat_police, pat_telephone, relative_name, relative_addr, rel_telephone,
	               unknown_patient, minor, userid, race_id, relative_email, pat_email,
	               CASE WHEN unknown_patient='N' THEN 'NO' ELSE 'YES' END as is_unknown,
	               CASE 
	                    WHEN marital_status='X' THEN 'Unknown'
	                    WHEN marital_status='M' THEN 'Married'
	                    WHEN marital_status='U' THEN 'Unmarried'
	                    WHEN marital_status='P' THEN 'PolyGamos'
	                    WHEN marital_status='W' THEN 'Widow'
	                    WHEN marital_status='D' THEN 'Divorced'
	                    WHEN marital_status='S' THEN 'Single'
	               END as mart_status,
	               COALESCE(split_part(pat_address,'^',1),' ') as address_line1,
	               COALESCE(split_part(pat_address,'^',2),' ') as address_line2,
	               COALESCE(split_part(pat_address,'^',3),' ') as adress_city,
	               CASE 
	                    WHEN UPPER(get_state_name(CAST(regexp_replace(split_part(pat_address,'^',4),'','0') AS int)))='UNKNOWN'
	                    THEN '' 
	                    ELSE get_state_name(CAST(regexp_replace(split_part(pat_address,'^',4),'','0') AS int)) 
	               END AS pat_state,
	               get_country_name_new(pat_address) as pat_country,
	               COALESCE((select nationality_name from mas_nationality where nationality_id=coalesce(p_citizenship,0)),'') as citizenship,
	               (SELECT race_name FROM mas_race where race_id=ipd_patient_basic_detail.race_id) as race_name,
	               to_char(current_timestamp,'dd/MM/yyyy hh:mi:ss AM') as sheet_gen_date_time
	        FROM ipd_patient_basic_detail
	        WHERE reg_no = :regNo AND hospital_id = :hospitalId AND ipd_admission_id = :admissionId
	        """, nativeQuery = true)
	    Optional<AdmissionDataProjection> findAdmissionData(@Param("hospitalId") int hospitalId,
	                                                        @Param("regNo") String regNo,
	                                                        @Param("admissionId") long admissionId);
	
	
	 @Query(value = """
		        SELECT mas_ward.ward_id AS wardId,
		               ward_name AS wardName
		        FROM mas_ward
		        INNER JOIN ipd_patient_admission_detail
		            ON mas_ward.ward_id = ipd_patient_admission_detail.adm_ward_id
		        WHERE reg_no = :regNo
		          AND ipd_patient_admission_detail.hospital_id = :hospitalId
		          AND ipd_admission_id = :admissionId
		          AND release_date IS NULL
		        """, nativeQuery = true)
		    Optional<AdmWardProjection> findWardName(@Param("hospitalId") int hospitalId,
		                                             @Param("regNo") String regNo,
		                                             @Param("admissionId") long admissionId);
}

