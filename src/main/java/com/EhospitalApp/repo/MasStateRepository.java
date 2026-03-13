package com.EhospitalApp.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.MasState;

@Repository
public interface MasStateRepository extends JpaRepository<MasState, Integer> {

	@Query("SELECT s.sname FROM MasState s WHERE s.scode = :scode")
	Optional<String> findSnameByScode(@Param("scode") Integer scode);

}
