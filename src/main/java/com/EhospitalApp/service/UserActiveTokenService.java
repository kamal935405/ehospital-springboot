package com.EhospitalApp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EhospitalApp.models.UserActiveToken;
import com.EhospitalApp.repo.UserActiveTokenRepo;

@Service
public class UserActiveTokenService {

	@Autowired
	private UserActiveTokenRepo repo;

	public void saveToken(String mobile, String token) {
		UserActiveToken entity = new UserActiveToken(mobile, token, System.currentTimeMillis());
		repo.save(entity);
	}

	public String getTokenForUser(String mobile) {
		Optional<UserActiveToken> opt = repo.findById(mobile);
		return opt.map(UserActiveToken::getJwtToken).orElse(null);
	}

	public boolean isUserLoggedInAnotherDevice(String mobile, String incomingToken) {
		Optional<UserActiveToken> opt = repo.findById(mobile);

		if (opt.isEmpty()) {
			return false;
		}
		String storedToken = opt.get().getJwtToken();

		return storedToken != null && !storedToken.equals(incomingToken);
	}

	public void logoutAllDevices(String mobile) {
		repo.deleteById(mobile);
	}

	public List<UserActiveToken> findAll() {
		return repo.findAll();
	}

	public void deleteByMobile(String mobile) {
		repo.deleteById(mobile);
	}

}
