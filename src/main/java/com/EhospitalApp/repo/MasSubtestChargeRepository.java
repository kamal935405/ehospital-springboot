package com.EhospitalApp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.MasSubtestCharge;
import com.EhospitalApp.models.MasSubtestChargeId;

@Repository
public interface MasSubtestChargeRepository extends JpaRepository<MasSubtestCharge, MasSubtestChargeId> {

	@Query("""
			SELECT m
			FROM MasSubtestCharge m
			WHERE m.id.testId = :testId
			AND m.id.subTestId = :subTestId
			AND m.id.pCatId = :pCatId
			AND m.id.pSubCatId = :pSubCatId
			""")
	List<MasSubtestCharge> getCharge(Integer testId, Integer subTestId, Integer pCatId, Integer pSubCatId);

}
