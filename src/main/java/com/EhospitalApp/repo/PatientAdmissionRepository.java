package com.EhospitalApp.repo;

import com.EhospitalApp.dto.PatientAdmissionProjection;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PatientAdmissionRepository {

	@PersistenceContext
	private EntityManager entityManager;

	@SuppressWarnings("unchecked")
	public List<PatientAdmissionProjection> findActiveAdmissionsByRegNo(String regNo) {
		String sql = """
			    SELECT 
			        ipad.ipd_admission_id AS ipdAdmissionId,
			        ipad.reg_no AS regNo,         
			        wa.ward_id AS wardId,
			        get_ward_name(wa.hospital_id, wa.ward_id) AS wardName,
			        get_sex_name(pd.p_sex) AS gender,
			        pd.p_mobile_no AS pMobileNo,
			        REPLACE(
			            UPPER(
			                COALESCE(pd.p_initial, '') || ' ' ||
			                COALESCE(pd.p_fname, '')   || ' ' ||
			                COALESCE(pd.p_mname, '')   || ' ' ||
			                COALESCE(pd.p_lname, '')
			            ),
			            '  ', ' '
			        ) AS name,
			        TO_CHAR(ipad.admission_date, 'dd/MM/yyyy') AS admDate,
			        AGE(current_date, pd.p_dob)::text AS age,
			        COALESCE(ipad.health_id, '') AS healthId,	
			        COALESCE(ipad.health_id_no, '') AS healthIdNo
			    FROM ipd_patient_admission_detail ipad
			    LEFT JOIN ward_admission wa
			        ON ipad.hospital_id = wa.hospital_id
			        AND ipad.reg_no = wa.reg_no
			        AND ipad.ipd_admission_id = wa.ipd_admission_id
			    RIGHT JOIN patient_detail pd
			        ON ipad.hospital_id = pd.hospital_id
			        AND ipad.reg_no = pd.reg_no
			    WHERE pd.hospital_id = 4
			      AND pd.reg_no = :regNo
			    ORDER BY ipad.admission_date DESC
			    """;

		Query query = entityManager.createNativeQuery(sql);
		query.setParameter("regNo", regNo);
		List<Object[]> results = query.getResultList();

		return results.stream()
			    .map(row -> new PatientAdmissionProjection(
			            row[0] != null ? ((Number) row[0]).longValue() : null,   // ipdAdmissionId
			            row[1] != null ? row[1].toString() : "",                // regNo
			            row[2] != null ? ((Number) row[2]).intValue() : null,   // wardId
			            row[3] != null ? row[3].toString() : "",                // wardName
			            row[4] != null ? row[4].toString() : "",                // gender
			            row[5] != null ? row[5].toString() : "",                // mobile
			            row[6] != null ? row[6].toString() : "",                // name
			            row[7] != null ? row[7].toString() : "",                // admission date
			            row[8] != null ? row[8].toString() : "",                // age
			            row[9] != null ? row[9].toString() : "",                // healthId
			            row[10] != null ? row[10].toString() : ""               // healthIdNo
			    ))
			    .toList();

	}

}
