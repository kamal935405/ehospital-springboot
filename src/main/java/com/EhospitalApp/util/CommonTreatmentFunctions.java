package com.EhospitalApp.util;

import java.util.HashMap;

public class CommonTreatmentFunctions {
	
	HashMap<Integer, String> onset = new HashMap();
	
	public String getOnsetSingleValue(Integer key) {
		return (String) this.onset.get(key);
	}

}
