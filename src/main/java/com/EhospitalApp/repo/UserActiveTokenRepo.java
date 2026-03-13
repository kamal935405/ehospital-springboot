package com.EhospitalApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.EhospitalApp.models.UserActiveToken;


public interface UserActiveTokenRepo extends JpaRepository<UserActiveToken, String> {

}
