package com.EhospitalApp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.dto.LabNormalRangeProjection;
import com.EhospitalApp.models.LabNomalRangesIdications;

@Repository
public interface LabNomalRangesIdicationsRepository extends JpaRepository<LabNomalRangesIdications, Long>{

	@Query(value = """
	        SELECT 
	            normal_lower_range AS normalLowerRange,
	            normal_upper_range AS normalUpperRange,
	            unit_id AS unitId,
	            unit,
	            age_dependent_yn AS ageDependentYn,
	            age_low AS ageLow,
	            age_low_unit AS ageLowUnit,
	            age_up AS ageUp,
	            age_up_unit AS ageUpUnit,
	            sex_dependent_yn AS sexDependentYn,
	            sex,
	            other_constrain_yn AS otherConstrainYn,
	            other_constrain AS otherConstrain,
	            spcl_remark AS spclRemark,
	            normal_range_flg AS normalRangeFlg,
	            other_constrain_text AS otherConstrainText
	        FROM mas_lab_nomal_range_idications
	        WHERE test_id = :testId AND subtest_id = :subTestId AND hospital_id = :hospitalId
	          AND (:isGenderAll = true OR sex = -1 OR sex = :sexInt)
	        ORDER BY display_order ASC
	        """, nativeQuery = true)
	    List<LabNormalRangeProjection> findRangesWithGenderCheck(
	        @Param("testId") int testId,
	        @Param("subTestId") int subTestId,
	        @Param("hospitalId") int hospitalId,
	        @Param("sexInt") int sexInt,
	        @Param("isGenderAll") boolean isGenderAll
	    );
	
	


}
