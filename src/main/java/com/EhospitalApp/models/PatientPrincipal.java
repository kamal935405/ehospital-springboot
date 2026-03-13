package com.EhospitalApp.models;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import io.jsonwebtoken.lang.Collections;

import java.util.Collection;


public class PatientPrincipal implements UserDetails{
	
	private final PatientDetails patient;

    public PatientPrincipal(PatientDetails patient) {
        this.patient = patient;
    }

    @Override
    public String getUsername() {
        return patient.getMobileNo(); // treat mobile as username
    }

    @Override
    public String getPassword() {
        return null; // or return OTP if you’re storing it temporarily
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList(); 
    }

    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return true; }

    public PatientDetails getPatient() {
        return patient;
    }

}
