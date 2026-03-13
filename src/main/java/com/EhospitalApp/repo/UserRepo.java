package com.EhospitalApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.Users;

@Repository
public interface UserRepo extends JpaRepository<Users, Integer>{

	 Users findByUsername(String username);
}
