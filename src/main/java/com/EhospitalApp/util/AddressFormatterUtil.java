package com.EhospitalApp.util;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.apache.commons.lang3.StringUtils;
import com.EhospitalApp.repo.MasCountryRepository;
import com.EhospitalApp.repo.MasStateRepository;

@Component
public class AddressFormatterUtil {

	@Autowired
	private MasStateRepository masStateRepository;

	@Autowired
	private MasCountryRepository masCountryRepository;

	public String formatAddress(String addressStr) {
		if (StringUtils.isBlank(addressStr)) {
			return "";
		}

		String[] parts = addressStr.split("\\^", 7);
		List<String> formattedParts = new ArrayList<>();

		for (int i = 0; i < parts.length; i++) {
			String part = parts[i].trim();
			if (StringUtils.isNotBlank(part)) {
				switch (i) {
				case 3: 
					Integer stateCode = parseInt(part, 0);
					String stateName = masStateRepository.findSnameByScode(stateCode).orElse("");
					;
					if (StringUtils.isNotBlank(stateName)) {
						formattedParts.add(stateName);
					}
					break;
				case 4: 
					formattedParts.add("Pin: " + part);
					break;
				case 6: 
					Integer countryCode = parseInt(part, 0);
					String countryName;
					if (countryCode == 91) {
						countryName = "INDIA";
					} else {
						countryName = masCountryRepository.findCountryNameByCountryCode(countryCode).orElse("");
					}

					if (StringUtils.isNotBlank(countryName)) {
						formattedParts.add(countryName);
					}
					break;
				default:
					formattedParts.add(part);
					break;
				}
			}
		}

		return String.join(", ", formattedParts);
	}

	private Integer parseInt(String str, int defaultValue) {
		try {
			return Integer.parseInt(str.trim());
		} catch (NumberFormatException e) {
			return defaultValue;
		}
	}

}
