package com.EhospitalApp.util;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.EhospitalApp.models.StateMaster;
import com.EhospitalApp.repo.StateMasterRepository;

@Component
public class AddressFormatter {

    @Autowired
    private StateMasterRepository stateMasterRepository;

	public String formatAddress(String inAddrStr) {
		if (inAddrStr == null || inAddrStr.isBlank()) {
			return "";
		}

		List<String> addressParts = Arrays.asList(inAddrStr.split("\\^"));
		StringBuilder formattedAddress = new StringBuilder();

		for (int counter = 0; counter < Math.min(7, addressParts.size()); counter++) {
			String part = addressParts.get(counter).trim();

			if (part.isEmpty()) {
				continue;
			}

			// Adjust for 0-based index vs PostgreSQL's 1-based index
			int position = counter + 1;

			switch (position) {
			case 4 -> {
				// Assuming getStateName is a method that converts state code to name
				String stateName = getStateName(part);
				formattedAddress.append(stateName).append(", ");
			}
			case 7 -> {

				String countryName = getCountryName(part);
				formattedAddress.append(countryName).append(", ");
			}
			case 5 -> formattedAddress.append("Pin:").append(part).append(", ");
			default -> formattedAddress.append(part).append(", ");
			}
		}

		if (formattedAddress.length() > 0) {
			formattedAddress.setLength(formattedAddress.length() - 2);
		}

		return formattedAddress.toString();
	}

	private String getStateName(String stateCode) {
        if (stateCode == null || stateCode.isBlank()) {
            return "";
        }

        try {
            Integer code = Integer.valueOf(stateCode);

            return stateMasterRepository.findById(code)
                    .map(StateMaster::getStateName)
                    .orElse(stateCode);

        } catch (NumberFormatException e) {
            return stateCode;
        }
    }

	private String getCountryName(String countryCode) {
		try {

			int code = Integer.parseInt(countryCode);

			return "India";
		} catch (NumberFormatException e) {
			return countryCode;
		}
	}

}
