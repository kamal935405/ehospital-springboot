package com.EhospitalApp.models;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.Collections;

public class NewPatientPrincipal implements UserDetails {
	
	
	 private final NewPatient newPatient;

	    public NewPatientPrincipal(NewPatient newPatient) {
	        this.newPatient = newPatient;
	    }

	    public NewPatient getNewPatient() {
	        return newPatient;
	    }

	    @Override
	    public Collection<? extends GrantedAuthority> getAuthorities() {
	        // Return roles/authorities if needed; adjust as per your auth model
	        return Collections.emptyList();
	    }

	    @Override
	    public String getPassword() {
	        // If you don't store a password for new patients, return null or blank
	        return null;
	    }

	    @Override
	    public String getUsername() {
	        // You might use email or mobileNumber as username
	        return newPatient.getMobileNo();
	    }

	    @Override
	    public boolean isAccountNonExpired() {
	        return true;
	    }

	    @Override
	    public boolean isAccountNonLocked() {
	        return true;
	    }

	    @Override
	    public boolean isCredentialsNonExpired() {
	        return true;
	    }

	    @Override
	    public boolean isEnabled() {
	        return true;
	    }

}
