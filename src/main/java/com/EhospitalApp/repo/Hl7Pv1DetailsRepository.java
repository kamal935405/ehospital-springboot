package com.EhospitalApp.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.EhospitalApp.dto.AdmittingDoctorProjection;
import com.EhospitalApp.dto.Hl7Pv1DetailsId;
import com.EhospitalApp.dto.Nk1DetailsProjection;
import com.EhospitalApp.models.Hl7Pv1Details;

public interface Hl7Pv1DetailsRepository extends JpaRepository<Hl7Pv1Details, Hl7Pv1DetailsId> {
	
	
	@Query(value = """
		    SELECT 
		        CASE WHEN admitting_doctor <> 'null' 
		             THEN split_part(admitting_doctor,'^',1)||' '||
		                  split_part(admitting_doctor,'^',2)||' '||
		                  split_part(admitting_doctor,'^',3)||' '||
		                  split_part(admitting_doctor,'^',4)
		        END AS admittingDoctor,

		        CASE WHEN attending_doctor <> 'null' 
		             THEN split_part(attending_doctor,'^',1)||' '||
		                  split_part(attending_doctor,'^',2)||' '||
		                  split_part(attending_doctor,'^',3)||' '||
		                  split_part(attending_doctor,'^',4)
		        END AS attendingDoctor
		    FROM hl7_pv1_details
		    WHERE regd_no = :regNo 
		      AND admission_id = :ipdAdmissionId 
		      AND hospital_id = :hospitalId
		    """,
		    nativeQuery = true)
		Optional<AdmittingDoctorProjection> findDoctorDetails(
		        @Param("regNo") String regNo,
		        @Param("ipdAdmissionId") String ipdAdmissionId,
		        @Param("hospitalId") String hospitalId
		);

	
	
	@Query(value = """
            SELECT 
             CASE 
                WHEN COALESCE(split_part(nk1_name,'^',1),' ')='1' THEN 'Mr.'
                WHEN COALESCE(split_part(nk1_name,'^',1),' ')='2' THEN 'Miss.'
                WHEN COALESCE(split_part(nk1_name,'^',1),' ')='3' THEN 'Mrs.'
             END
             || ' ' || COALESCE(split_part(nk1_name,'^',2),' ') 
             || ' ' || COALESCE(split_part(nk1_name,'^',3),' ')
             || ' ' || COALESCE(split_part(nk1_name,'^',4),' ') AS nk1Name,
             
             COALESCE(split_part(address,'^',1),' ') AS addrPart1,
             COALESCE(split_part(address,'^',2),' ') AS addrPart2,
             COALESCE(split_part(address,'^',3),' ') AS addrCity,
             get_state_name(CAST(regexp_replace(split_part(address,'^',4),'','0') AS int)) AS addrState,
             phone AS phone,
             COALESCE(split_part(address,'^',5),' ') AS addrPin
             
            FROM hl7_nk1_details
            WHERE regd_no = :regNo
              AND hospital_id = :hospitalId
            """, nativeQuery = true)
    Nk1DetailsProjection findNk1Details(
            @Param("hospitalId") String hospitalId,
            @Param("regNo") String regNo
    );
	
	

}
