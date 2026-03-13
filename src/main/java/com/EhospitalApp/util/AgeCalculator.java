package com.EhospitalApp.util;

import java.time.LocalDate;
import java.time.Period;
import java.util.Date;

public class AgeCalculator {

	public static String calculateAge(LocalDate birthDate) {
	    if (birthDate == null) {
	        return null; // or return "" based on your requirement
	    }

	    Period age = Period.between(birthDate, LocalDate.now());

	    return age.getYears() + " years " +
	           age.getMonths() + " months " +
	           age.getDays() + " days";
	}



}
