package com.EhospitalApp.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.dto.AdditionalAdmissionDataProjection;
import com.EhospitalApp.dto.ForeignPatientIdProjection;
import com.EhospitalApp.dto.MlcInfoProjection;
import com.EhospitalApp.models.IpdPatientAdmissionDetail;

@Repository
public interface AdmissionDetailsRepository extends JpaRepository<IpdPatientAdmissionDetail, Long> {

	@Query(value = """
			    SELECT
			        COALESCE(scheme_name,'') AS scheme_name,
			        COALESCE(pm_jay_no,'') AS pm_jay_no,
			        COALESCE(authorization_no,'') AS authorization_no,
			        COALESCE(authorized_amount::text,'') AS authorized_amount,
			        COALESCE(golden_card_no,'') AS golden_card_no,
			        COALESCE(bill_receipt_no,'') AS bill_receipt_no,
			        COALESCE(bill_receipt_amount::text,'') AS bill_receipt_amount,
			        COALESCE(advance_recipt_no,'') AS adv_receipt_no,
			        COALESCE(advance_amount::text,'') AS adv_receipt_amount,
			        COALESCE(duration_of_stay::text,'') AS duration_of_stay,
			        COALESCE(is_mlc,'') AS is_mlc,
			        get_admission_type_name(COALESCE(admission_type,0), :hospitalId) AS admission_type,
			        COALESCE(recommended_by,'') AS recommended_by,
			        COALESCE(is_deferred,'') AS is_deferred,
			        COALESCE(deferred_by,'') AS deferred_by,
			        COALESCE(exempted_type,'') AS exempted_type,
			        COALESCE(exempted_by,'') AS exempted_by,
			        COALESCE(brought_by,'') AS brought_by,
			        COALESCE(ipd_admission_id_by_group,'') AS ipd_admission_id_by_group,
			        COALESCE(recommended_by,'') AS recomded_by,
					COALESCE(get_ipd_dept_counter_name(:hospitalId, adm_dept_id),'') AS counter_name
			    FROM ipd_patient_admission_detail
			    WHERE reg_no = :regNo
			      AND ipd_admission_id = :admissionId
			      AND hospital_id = :hospitalId
			""", nativeQuery = true)
	Optional<AdditionalAdmissionDataProjection> findAdditionalAdmissionData(@Param("hospitalId") int hospitalId,
			@Param("regNo") String regNo, @Param("admissionId") Long admissionId);

	
	
	
	@Query(value = """
		    SELECT COALESCE(referring_mlc_no,'') AS referring_mlc_no
		    FROM ipd_patient_admission_mlc_detail
		    WHERE hospital_id = :hospitalId
		      AND ipd_admission_id = :admissionId
		      AND reg_no = :regNo
		""", nativeQuery = true)
		Optional<MlcInfoProjection> findMlcInfo(
		        @Param("hospitalId") Integer hospitalId,
		        @Param("admissionId") Long admissionId,
		        @Param("regNo") String regNo
		);
	
	
	@Query(value = """
            SELECT coalesce(foreign_patient_id,'') AS foreignPatientId
            FROM ipd_patient_admission_detail
            WHERE hospital_id = :hospitalId
              AND ipd_admission_id = :ipdAdmissionId
              AND reg_no = :regNo
            """, nativeQuery = true)
    ForeignPatientIdProjection findIdentityData(
            @Param("hospitalId") Integer hospitalId,
            @Param("ipdAdmissionId") Long ipdAdmissionId,
            @Param("regNo") String regNo
    );


}
