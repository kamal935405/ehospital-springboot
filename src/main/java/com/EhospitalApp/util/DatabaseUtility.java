package com.EhospitalApp.util;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

@Component
public class DatabaseUtility {
	
	private final DataSource dataSource;

    public DatabaseUtility(DataSource dataSource) {
        this.dataSource = dataSource;
    }
    
    
    
    
    public BigDecimal saveNewPatientEntry(
            String patientName,
            Short gender,
            String pAddress,
            String dob,
            Short stateCode,
            Short countryCode,
            String mobileNo,
            String email,
            Short billingType,
            Short religion,
            Short hospitalId,
            String entFrom,
            String fathersName,
            String mothersName,
            String guardianRel,
            String cghscardno,
            String bplVerifiedBy,
            String jailDetails,
            String othersDetails,
            Integer isNewFollowup,
            Integer birthOrder,
            Integer parity,
            Integer gravida,
            Integer pregnancyIndicator,
            Integer durationOfPregnancy,
            String prvRegNo,
            String irchNo,
            String irchClinicNo,
            String clinicRegNo,
            String ctvsNo,
            String refEhsNo) throws SQLException {

        BigDecimal appointmentId = null;
        String query = "SELECT appointment.app_save_without_uhid_demographic_det(?,?::SMALLINT,?,?,?::SMALLINT,?::SMALLINT,?,?,?::SMALLINT,?::SMALLINT,?::SMALLINT,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection conn = dataSource.getConnection();
             CallableStatement cs = conn.prepareCall(query)) {

            int i = 1;

            // Set input parameters
            cs.setString(i++, patientName);
            cs.setObject(i++, gender, java.sql.Types.SMALLINT); // Use setObject for SMALLINT
            cs.setString(i++, pAddress);
            cs.setString(i++, dob);
            cs.setObject(i++, stateCode, java.sql.Types.SMALLINT);
            cs.setObject(i++, countryCode, java.sql.Types.SMALLINT);
            cs.setString(i++, mobileNo);
            cs.setString(i++, email);
            cs.setObject(i++, billingType, java.sql.Types.SMALLINT);
            cs.setObject(i++, religion, java.sql.Types.SMALLINT);
            cs.setObject(i++, hospitalId, java.sql.Types.SMALLINT);
            cs.setString(i++, entFrom);
            cs.setString(i++, fathersName);
            cs.setString(i++, mothersName);
            cs.setString(i++, guardianRel);
            cs.setString(i++, cghscardno);
            cs.setString(i++, bplVerifiedBy);
            cs.setString(i++, jailDetails);
            cs.setString(i++, othersDetails);
            cs.setObject(i++, isNewFollowup, java.sql.Types.INTEGER);
            cs.setObject(i++, birthOrder, java.sql.Types.INTEGER);
            cs.setObject(i++, parity, java.sql.Types.INTEGER);
            cs.setObject(i++, gravida, java.sql.Types.INTEGER);
            cs.setObject(i++, pregnancyIndicator, java.sql.Types.INTEGER);
            cs.setObject(i++, durationOfPregnancy, java.sql.Types.INTEGER);
            cs.setString(i++, prvRegNo);
            cs.setString(i++, irchNo);
            cs.setString(i++, irchClinicNo);
            cs.setString(i++, clinicRegNo);
            cs.setString(i++, ctvsNo);
            cs.setString(i++, refEhsNo);

            // Execute the query
            var resultSet = cs.executeQuery();

            // Retrieve the output (appointment ID)
            if (resultSet.next()) {
                appointmentId = resultSet.getBigDecimal(1); // First column
            }
        }

        // Return the appointment ID
        return appointmentId;
    }

    public void logError(Short hospitalId, String methodName, String errorMessage) {
        // Placeholder for error logging logic
        System.err.println("Error in " + methodName + " (Hospital ID: " + hospitalId + "): " + errorMessage);
    }


	


	
	
	/*
	 * public BigDecimal saveNewPatientEntry(List<Object> parameters) throws
	 * SQLException { BigDecimal appointmentId = null; String query =
	 * "{? = call appointment.app_save_without_uhid_demographic_det(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}"
	 * ;
	 * 
	 * try (Connection conn = dataSource.getConnection(); CallableStatement cs =
	 * conn.prepareCall(query)) {
	 * 
	 * // Register output parameter for the appointment ID
	 * cs.registerOutParameter(1, java.sql.Types.NUMERIC);
	 * 
	 * // Set input parameters dynamically from the parameter list for (int i = 0; i
	 * < parameters.size(); i++) { Object param = parameters.get(i); if (param
	 * instanceof String) { cs.setString(i + 2, (String) param); } else if (param
	 * instanceof Short) { cs.setShort(i + 2, (Short) param); } else if (param
	 * instanceof Integer) { cs.setInt(i + 2, (Integer) param); } else {
	 * cs.setObject(i + 2, param); // Fallback for other types } }
	 * 
	 * // Execute the function cs.execute();
	 * 
	 * // Retrieve the output (appointment ID) appointmentId = cs.getBigDecimal(1);
	 * }
	 * 
	 * // Return the appointment ID as a BigDecimal return appointmentId; }
	 * 
	 * public void logError(Short hospitalId, String methodName, String
	 * errorMessage) { // Placeholder for error logging logic
	 * System.err.println("Error in " + methodName + " (Hospital ID: " + hospitalId
	 * + "): " + errorMessage); }
	 */

}
