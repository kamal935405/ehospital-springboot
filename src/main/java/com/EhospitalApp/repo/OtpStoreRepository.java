package com.EhospitalApp.repo;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.OtpStore;

import jakarta.transaction.Transactional;

@Repository
public interface OtpStoreRepository extends JpaRepository<OtpStore, String> {

	@Modifying
	@Transactional
	@Query("DELETE FROM OtpStore o WHERE o.expiry < :now")
	int deleteExpiredOtps(LocalDateTime now);

}
