package com.EhospitalApp.service;

import java.math.BigDecimal;
import java.sql.ResultSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.EhospitalApp.models.IpdPatientBasicDetailDto;
import com.EhospitalApp.models.IpdPatientBasicDetailInterfaceDto;
import com.EhospitalApp.models.IpdPatientDischargeInterfaceDto;
import com.EhospitalApp.repo.IpdPatientBasicDetailRepository;
import com.EhospitalApp.repo.IpdPatientDischargeRepository;
import com.EhospitalApp.repo.IpdPatientDischargeRepository;

@Service
public class IpdPatientBasicDetailService {

	private JdbcTemplate jdbcTemplate;

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	@Autowired
	private IpdPatientBasicDetailRepository ipdPatientBasicDetailRepository;
	
	@Autowired
	private IpdPatientDischargeRepository ipdPatientDischargeRepository;

	public IpdPatientBasicDetailDto ipdPatientDetial(String regno, String ipdAdmid) {

		IpdPatientBasicDetailDto ipdData = new IpdPatientBasicDetailDto();
		ipdData.setRegistrationno(regno);
		ipdData.setIpdAdmID(ipdAdmid);
		ipdData.setAdmissionstatus("Admitted");
		ipdData.setUnknownPatient(isUnknownPatient(regno, ipdAdmid) ? "Y" : "N");

		setDischargedata(ipdData, regno, ipdAdmid);
		setDeceasedata(ipdData, regno, ipdAdmid);
		setPatientDepartment(ipdData, regno, ipdAdmid);
		setPatientUnit(ipdData, regno, ipdAdmid);
		setPatientWard(ipdData, regno, ipdAdmid);
		setPatientBed(ipdData, regno, ipdAdmid);
		setPatientVisitDetails(ipdData, regno, ipdAdmid);
		setPatientReleaseCause(ipdData, regno, ipdAdmid);

		BigDecimal ipdAdmidDecimal = new BigDecimal(ipdAdmid);
		 IpdPatientBasicDetailInterfaceDto projection = ipdPatientBasicDetailRepository.findPatientBasicDetails(regno, ipdAdmidDecimal)
        .orElseThrow(() -> new RuntimeException("Patient not found"));
		 
		 mapToIpdPatientDetailDto(ipdData,projection);
		 
		 
		 IpdPatientDischargeInterfaceDto discharge = ipdPatientDischargeRepository
				    .findPatientDischargeDetails(ipdAdmidDecimal, regno)
				    .orElseThrow(() -> new RuntimeException("Discharge details not found"));
				
		 
		 
		mapDischargeToIpdPatientDetailDto(discharge, ipdData); 
		
		
		//loadPatientBasicDetails(ipdData, regno, ipdAdmid);
		//loadPatientDemographicDetails(ipdData, regno, ipdAdmid);

		ipdData.setFormatAgeDisplay(
				formatAgeDisplay(ipdData.getAgeYy(), ipdData.getAgeMonth(), ipdData.getAgeDay(), ipdData.getAgeHour()));

		// Set patient name
		String patientName = constructPatientName(ipdData.getPfname(), ipdData.getPmname(), ipdData.getPlname());
		ipdData.setPatName(patientName);

		return ipdData;

	}

	private void mapDischargeToIpdPatientDetailDto(IpdPatientDischargeInterfaceDto src,
			IpdPatientBasicDetailDto dto) {
	   
		dto.setReleaseDate(src.getDisDate());
	    dto.setPdisease(src.getDisease());
	    dto.setTreatment(src.getTreatmentGiven());
	    dto.setCondition(src.getPatientCondOnDischarge());
	    dto.setIcdCode(src.getIcd());
	    dto.setTmp_disTime(src.getDisTime());
	    dto.setDrName(src.getDisMoName());
	    dto.setNextopddate(src.getOpdNextVisitDate());
	    dto.setNextopdtime(src.getOpdNextVisitTime());
	    dto.setNextspclinicdate(src.getSplClinicNextVisitDate());
	    dto.setNextspclinictime(src.getSplClinicNextVisitTime());
	    dto.setAdvice(src.getAdviceOnDischarge());
	    dto.setRelCause(src.getReleasedescription());
	    dto.setIndication(src.getPatientIndications());
	    dto.setBrfClinicHist(src.getPatientClinicalHistory());
	    dto.setInvestigation(src.getPatientInvestigations());
	    dto.setBond(src.getBondsigned());
	
	}

	private void mapToIpdPatientDetailDto(IpdPatientBasicDetailDto dto,
			IpdPatientBasicDetailInterfaceDto src) {
		
		
		 // Guardian details
	    dto.setGuardianName(src.getGuardianName());
	    dto.setGuardianRelation(src.getGuardianRelation());

	    // Age (you may want to format it as "YY/MM/DD/HH")
	    String ageDisplay = "";
	    if (src.getAgeYy() != null) ageDisplay += src.getAgeYy() + "y ";
	    if (src.getAgeMonth() != null) ageDisplay += src.getAgeMonth() + "m ";
	    if (src.getAgeDay() != null) ageDisplay += src.getAgeDay() + "d ";
	    dto.setAge(ageDisplay.trim());
	   

	    // Marital & Occupation
	    dto.setMaritalStatus(src.getMaritalStatus());
	    dto.setOccupation(src.getOccupation());

	    // Birth date
	    dto.setPdob(src.getPdob());

	    // Cast / Race
	    if (src.getCastId() != null) dto.setRaceid(String.valueOf(src.getCastId()));
	    if (src.getRaceId() != null) dto.setDistid(String.valueOf(src.getRaceId()));
	    dto.setRacename(src.getRaceName());
	    dto.setCastName(src.getCastName());

	    // Address
	    dto.setPaddress(src.getPatAddress());
	    dto.setPatLocality(src.getPatLocality());
	    dto.setPatCity(src.getPatCity());
	    dto.setPatPo(src.getPatPo());
	    dto.setPatPin(src.getPatPin());
	    dto.setDistid(src.getPatDistrict());

	    // Police & Telephone
	    dto.setPoliceCase(src.getPatPolice());
	    dto.setPatTelephone(src.getPatTelephone());

	    // Relatives
	    dto.setRelativeName(src.getRelativeName());
	    dto.setRelativeAddr(src.getRelativeAddr());
	    dto.setRelTelephone(src.getRelTelephone());

	    // Patient basics
	    dto.setPfname(src.getPfname());
	    dto.setPmname(src.getPmname());
	    dto.setPlname(src.getPlname());
	    dto.setPsex(src.getPsex());
	    dto.setPatientid(src.getPatientId());

	    // Sex & State
	    dto.setSexname(src.getSexName());
	    dto.setSname(src.getSname());
	    dto.setScode(src.getScode());

	    // Unknown patient flag
	    dto.setIsRefpatient(src.getUnknownPatient());
		
	}

	private String formatAgeDisplay(String ageYy, String ageMonth, String ageDay, String ageHour) {
		StringBuilder ageDisplay = new StringBuilder();

		if (ageYy != null && ageYy.trim().length() > 0) {
			ageDisplay.append(ageYy).append(" Years");
		}
		if (ageMonth != null && ageMonth.trim().length() > 0) {
			ageDisplay.append(" ").append(ageMonth).append(" Months");
		}
		if (ageDay != null && ageDay.trim().length() > 0) {
			ageDisplay.append(" ").append(ageDay).append(" Days");
		}
		if (ageHour != null && ageHour.trim().length() > 0) {
			ageDisplay.append(" ").append(ageHour).append(" Hours");
		}

		return ageDisplay.toString().trim();
	}

	private String constructPatientName(String pfname, String pmname, String plname) {
		String patientName = (pfname + " " + pmname + " " + plname).trim();
		if (patientName.equalsIgnoreCase("UKNOWN UKNOWN UKNOWN")) {
			return "Unknown";
		}
		return patientName;
	}

	@SuppressWarnings("deprecation")
	private void loadPatientDemographicDetails(IpdPatientBasicDetailDto ipdData, String regno, String ipdAdmid) {
		String sql = "SELECT " + "ipd_patient_basic_detail.reg_no, " + "ipd_patient_basic_detail.guardian_name, "
				+ "ipd_patient_basic_detail.guardian_relation, " + "ipd_patient_basic_detail.age_yy, "
				+ "ipd_patient_basic_detail.age_month, " + "ipd_patient_basic_detail.age_day, "
				+ "ipd_patient_basic_detail.age_hour, " + "ipd_patient_basic_detail.marital_status, "
				+ "mas_cast.cast_name, " + "ipd_patient_basic_detail.occupation, "
				+ "ipd_patient_basic_detail.birth_date, " + "ipd_patient_basic_detail.cast_id, "
				+ "ipd_patient_basic_detail.race_id, " + "ipd_patient_basic_detail.pat_address, "
				+ "ipd_patient_basic_detail.pat_locality, " + "ipd_patient_basic_detail.pat_city, "
				+ "ipd_patient_basic_detail.pat_po, " + "ipd_patient_basic_detail.pat_pin, "
				+ "ipd_patient_basic_detail.pat_district, " + "patient_detail.scode, " + "mas_state.sname, "
				+ "ipd_patient_basic_detail.pat_police, " + "ipd_patient_basic_detail.pat_telephone, "
				+ "ipd_patient_basic_detail.relative_name, " + "ipd_patient_basic_detail.relative_addr, "
				+ "ipd_patient_basic_detail.rel_telephone, " + "ipd_patient_basic_detail.unknown_patient, "
				+ "patient_detail.p_fname, " + "patient_detail.p_mname, " + "patient_detail.p_lname, "
				+ "patient_detail.p_sex, " + "patient_detail.patient_id, "
				+ "TO_CHAR(patient_detail.p_dob,'dd/MM/yyyy') AS p_dob, " + "race_name, " + "sex_name, "
				+ "ipd_patient_basic_detail.cast_id AS cast_id1, " + "patient_detail.race_id AS race_id1 "
				+ "FROM patient_detail " + "INNER JOIN ipd_patient_basic_detail "
				+ "    ON patient_detail.reg_no = ipd_patient_basic_detail.reg_no "
				+ "INNER JOIN ipd_patient_admission_detail "
				+ "    ON ipd_patient_basic_detail.reg_no = ipd_patient_admission_detail.reg_no "
				+ "   AND ipd_patient_basic_detail.ipd_admission_id = ipd_patient_admission_detail.ipd_admission_id "
				+ "LEFT JOIN mas_cast " + "    ON ipd_patient_basic_detail.cast_id = mas_cast.cast_id "
				+ "LEFT JOIN mas_sex " + "    ON patient_detail.p_sex = mas_sex.sex_id " + "LEFT JOIN mas_race "
				+ "    ON ipd_patient_basic_detail.race_id = mas_race.race_id " + "LEFT JOIN mas_state "
				+ "    ON ipd_patient_basic_detail.pat_state = mas_state.scode "
				+ "WHERE ipd_patient_basic_detail.reg_no = '" + regno + "' "
				+ "AND ipd_patient_admission_detail.ipd_admission_id = " + ipdAdmid;

		StringBuilder page = new StringBuilder();

		try {
			jdbcTemplate.query(sql, (ResultSet rs) -> {
				while (rs.next()) {
					ipdData.setGuardianName(rs.getString("guardian_name"));
					ipdData.setGuardianRelation(rs.getString("guardian_relation"));
					ipdData.setAgeYy(rs.getString("age_yy"));
					ipdData.setAgeMonth(rs.getString("age_month"));
					ipdData.setAgeDay(rs.getString("age_day"));
					ipdData.setAgeHour(rs.getString("age_hour"));
					ipdData.setMaritalStatus(rs.getString("marital_status"));
					ipdData.setCastName(rs.getString("cast_name"));
					ipdData.setOccupation(rs.getString("occupation"));
					ipdData.setBirthDate(rs.getString("birth_date"));
					ipdData.setCastId(rs.getString("cast_id"));
					ipdData.setRaceid(rs.getString("race_id"));
					ipdData.setPatAddress(rs.getString("pat_address"));
					ipdData.setPatLocality(rs.getString("pat_locality"));
					ipdData.setPatCity(rs.getString("pat_city"));
					ipdData.setPatPo(rs.getString("pat_po"));
					ipdData.setPatPin(rs.getString("pat_pin"));
					ipdData.setPatDistrict(rs.getString("pat_district"));
					ipdData.setScode(rs.getString("scode"));
					ipdData.setSname(rs.getString("sname"));
					ipdData.setPatPolice(rs.getString("pat_police"));
					ipdData.setPatTelephone(rs.getString("pat_telephone"));
					ipdData.setRelativeName(rs.getString("relative_name"));
					ipdData.setRelativeAddr(rs.getString("relative_addr"));
					ipdData.setRelTelephone(rs.getString("rel_telephone"));
					ipdData.setUnknownPatient(rs.getString("unknown_patient"));
					ipdData.setPfname(rs.getString("p_fname"));
					ipdData.setPmname(rs.getString("p_mname"));
					ipdData.setPlname(rs.getString("p_lname"));
					ipdData.setPsex(rs.getString("p_sex"));
					ipdData.setPatientid(rs.getString("patient_id"));
					ipdData.setPdob(rs.getString("p_dob"));
					ipdData.setRacename(rs.getString("race_name"));
					ipdData.setSexname(rs.getString("sex_name"));

					if (ipdData.getAgeYy() != null && !ipdData.getAgeYy().trim().isEmpty()) {
						page.append(ipdData.getAgeYy()).append(" Years ");
					}
					if (ipdData.getAgeMonth() != null && !ipdData.getAgeMonth().trim().isEmpty()) {
						page.append(ipdData.getAgeMonth()).append(" Months ");
					}
					if (ipdData.getAgeDay() != null && !ipdData.getAgeDay().trim().isEmpty()) {
						page.append(ipdData.getAgeDay()).append(" Days ");
					}
					if (ipdData.getAgeHour() != null && !ipdData.getAgeHour().trim().isEmpty()) {
						page.append(ipdData.getAgeHour()).append(" Hours ");
					}
				}
			});
			ipdData.setPage(page.toString().trim());
			ipdData.setPatName(ipdData.getPfname() + " " + ipdData.getPmname() + " " + ipdData.getPlname());
			if (ipdData.getPatName().equalsIgnoreCase("UKNOWN UKNOWN UKNOWN")) {
				ipdData.setPatName("Unknown");
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
	}

	public boolean isUnknownPatient(String regno, String ipdAdmid) {
		String sql = "SELECT Unknown_Patient FROM ipd_patient_basic_detail WHERE reg_no = ? AND ipd_admission_id = ?";

		try {
			return jdbcTemplate.queryForObject(sql,
					(rs, rowNum) -> "Y".equalsIgnoreCase(rs.getString("Unknown_Patient")), regno, ipdAdmid);
		} catch (Exception e) {
			return false;
		}
	}

	@SuppressWarnings("deprecation")
	private void loadPatientBasicDetails(IpdPatientBasicDetailDto ipdData, String regno, String ipdAdmid) {
	    // Use parameterized query and explicitly list all needed columns
	    String sql = "SELECT "
	        + "ipd.guardian_name, ipd.guardian_relation, "
	        + "ipd.age_yy, ipd.age_month, ipd.age_day, ipd.age_hour, "
	        + "ipd.marital_status, ipd.occupation, ipd.birth_date, "
	        + "ipd.cast_id, ipd.race_id, ipd.pat_address, "
	        + "ipd.pat_locality, ipd.pat_city, ipd.pat_po, "
	        + "ipd.pat_pin, ipd.pat_district, ipd.pat_police, "
	        + "ipd.pat_telephone, ipd.relative_name, "
	        + "ipd.relative_addr, ipd.rel_telephone, "
	        + "ipd.unknown_patient, "
	        + "pd.p_fname, pd.p_mname, pd.p_lname, pd.p_sex, "
	        + "pd.patient_id, TO_CHAR(pd.p_dob,'dd/MM/yyyy') AS p_dob, "
	        + "mc.cast_name, msex.sex_name, mr.race_name, "
	        + "ms.sname, pd.scode "
	        + "FROM ipd_patient_basic_detail ipd "
	        + "INNER JOIN patient_detail pd ON ipd.reg_no = pd.reg_no "
	        + "LEFT JOIN mas_cast mc ON ipd.cast_id = mc.cast_id "
	        + "LEFT JOIN mas_sex msex ON pd.p_sex = msex.sex_id "
	        + "LEFT JOIN mas_race mr ON ipd.race_id = mr.race_id "
	        + "LEFT JOIN mas_state ms ON ipd.pat_state = ms.scode "
	        + "WHERE ipd.reg_no = ? AND ipd.ipd_admission_id = ?";

	    StringBuilder page = new StringBuilder();
	    
	    try {
	        jdbcTemplate.query(sql, new Object[]{regno, ipdAdmid}, rs -> {
	            if (rs.next()) {
	                ipdData.setGuardianName(rs.getString("guardian_name"));
	                ipdData.setGuardianRelation(rs.getString("guardian_relation"));
	                ipdData.setAgeYy(rs.getString("age_yy"));
	                ipdData.setAgeMonth(rs.getString("age_month"));
	                ipdData.setAgeDay(rs.getString("age_day"));
	                ipdData.setAgeHour(rs.getString("age_hour"));
	                ipdData.setMaritalStatus(rs.getString("marital_status"));
	                ipdData.setOccupation(rs.getString("occupation"));
	                ipdData.setBirthDate(rs.getString("birth_date"));
	                ipdData.setCastId(rs.getString("cast_id"));
	                ipdData.setRaceid(rs.getString("race_id"));
	                ipdData.setPatAddress(rs.getString("pat_address"));
	                ipdData.setPatLocality(rs.getString("pat_locality"));
	                ipdData.setPatCity(rs.getString("pat_city"));
	                ipdData.setPatPo(rs.getString("pat_po"));
	                ipdData.setPatPin(rs.getString("pat_pin"));
	                ipdData.setPatDistrict(rs.getString("pat_district"));
	                ipdData.setPatPolice(rs.getString("pat_police"));
	                ipdData.setPatTelephone(rs.getString("pat_telephone"));
	                ipdData.setRelativeName(rs.getString("relative_name"));
	                ipdData.setRelativeAddr(rs.getString("relative_addr"));
	                ipdData.setRelTelephone(rs.getString("rel_telephone"));
	                ipdData.setUnknownPatient(rs.getString("unknown_patient"));
	                ipdData.setPfname(rs.getString("p_fname"));
	                ipdData.setPmname(rs.getString("p_mname"));
	                ipdData.setPlname(rs.getString("p_lname"));
	                ipdData.setPsex(rs.getString("p_sex"));
	                ipdData.setPatientid(rs.getString("patient_id"));
	                ipdData.setPdob(rs.getString("p_dob"));
	                ipdData.setCastName(rs.getString("cast_name"));
	                ipdData.setSexname(rs.getString("sex_name"));
	                ipdData.setRacename(rs.getString("race_name"));
	                ipdData.setSname(rs.getString("sname"));
	                ipdData.setScode(rs.getString("scode"));

	                // Build age display string
	                if (ipdData.getAgeYy() != null && !ipdData.getAgeYy().trim().isEmpty()) {
	                    page.append(ipdData.getAgeYy()).append(" Years ");
	                }
	                if (ipdData.getAgeMonth() != null && !ipdData.getAgeMonth().trim().isEmpty()) {
	                    page.append(ipdData.getAgeMonth()).append(" Months ");
	                }
	                if (ipdData.getAgeDay() != null && !ipdData.getAgeDay().trim().isEmpty()) {
	                    page.append(ipdData.getAgeDay()).append(" Days ");
	                }
	                if (ipdData.getAgeHour() != null && !ipdData.getAgeHour().trim().isEmpty()) {
	                    page.append(ipdData.getAgeHour()).append(" Hours ");
	                }
	            }
	        });
	    } catch (DataAccessException e) {
	       
	        throw new RuntimeException("Failed to load patient basic details", e);
	    }
	}

	/*
	 * private void loadPatientAdditionalDetails(IpdPatientBasicDetailDto ipdData,
	 * String regno, String ipdAdmid) {
	 * 
	 * String deceasedSql =
	 * "SELECT to_char(death_date,'dd/MM/yyyy') as death_date, " +
	 * "to_char(to_timestamp(death_time,'HH12:MI:SS AM'),'HH12:MI:SS AM') as death_time "
	 * + "FROM ipd_patient_death_detail_temp " +
	 * "WHERE reg_no = ? AND ipd_admission_id = ?";
	 * 
	 * jdbcTemplate.query(deceasedSql, (rs) -> {
	 * ipdData.setDeceasedDate(rs.getString("death_date"));
	 * ipdData.setDeceasedTime(rs.getString("death_time"));
	 * ipdData.setAdmissionstatus("Deceased"); }, regno, ipdAdmid);
	 * 
	 * // Check death certificate status String certSql =
	 * "SELECT COUNT(*) as cnt FROM ipd_patient_death_detail " +
	 * "WHERE reg_no = ? AND ipd_admission_id = ?";
	 * 
	 * Integer certCount = jdbcTemplate.queryForObject(certSql, Integer.class,
	 * regno, ipdAdmid); ipdData.setDeathCerificateStatus(certCount != null &&
	 * certCount > 0 ? "issued" : "not issued");
	 * 
	 * // Load discharge data if exists String dischargeSql =
	 * "SELECT to_char(dis_date,'dd/MM/yyyy') as dis_date, " +
	 * "to_char(to_timestamp(dis_time,'HH12:MI:SS AM'),'HH12:MI:SS AM') as dis_time "
	 * + "FROM ipd_patient_discharge_detail " +
	 * "WHERE reg_no = ? AND ipd_admission_id = ?";
	 * 
	 * jdbcTemplate.query(dischargeSql, (rs) -> {
	 * ipdData.setDischargeDate(rs.getString("dis_date"));
	 * ipdData.setDischargeTime(rs.getString("dis_time"));
	 * ipdData.setAdmissionstatus("Discharged"); }, regno, ipdAdmid); }
	 */

	public void setDischargedata(IpdPatientBasicDetailDto ipdData, String regno, String ipdAdmid) {

		String sql = "Select to_char(dis_date,'dd/MM/yyyy') as dis_date,"
				+ "to_char(to_timestamp(dis_time,'HH12:MI:SS AM'),'HH12:MI:SS AM') as dis_time "
				+ "from ipd_patient_discharge_detail where reg_no='" + regno + "' and ipd_admission_id=" + ipdAdmid;

		try {

			jdbcTemplate.query(sql, (ResultSet rs) -> {
				while (rs.next()) {
					ipdData.setDischargeDate(rs.getString("dis_date"));
					ipdData.setDischargeTime(rs.getString("dis_time"));
					ipdData.setAdmissionstatus("Discharged");
				}
				return null;
			});
		} catch (DataAccessException e) {
			e.printStackTrace();

		}
	}

	/*
	 * private void setDeceasedata(IpdPatientBasicDetailDto ipdData, String regno,
	 * String ipdAdmid) { String sql =
	 * "SELECT to_char(death_date,'dd/MM/yyyy') as death_date, " +
	 * "to_char(to_timestamp(death_time,'HH12:MI:SS AM'),'HH12:MI:SS AM') as death_time "
	 * +
	 * "FROM ipd_patient_death_detail_temp WHERE reg_no = ? AND ipd_admission_id = ?"
	 * ;
	 * 
	 * jdbcTemplate.query(sql, (ResultSet rs) -> {
	 * ipdData.setDeceasedDate(rs.getString("death_date"));
	 * ipdData.setDeceasedTime(rs.getString("death_time"));
	 * ipdData.setAdmissionstatus("Deceased"); }, regno, ipdAdmid);
	 * 
	 * ipdData.setDeathCerificateStatus("not issued"); String certSql =
	 * "SELECT COUNT(*) as cnt FROM ipd_patient_death_detail " +
	 * "WHERE reg_no = ? AND ipd_admission_id = ?";
	 * 
	 * Integer count = jdbcTemplate.queryForObject(certSql, Integer.class, regno,
	 * ipdAdmid); if (count != null && count > 0) {
	 * ipdData.setDeathCerificateStatus("issued"); } }
	 * 
	 * private void setPatientDepartment(IpdPatientBasicDetailDto ipdData, String
	 * regno, String ipdAdmid) { String sql =
	 * "SELECT mas_department.dept_id, mas_department.dept_name " +
	 * "FROM mas_department, department_admission " +
	 * "WHERE mas_department.dept_id = department_admission.dept_id " +
	 * "AND department_admission.reg_no = ? " +
	 * "AND department_admission.ipd_admission_id = ? " +
	 * "AND department_admission.admission_date = (" +
	 * "    SELECT max(admission_date) FROM department_admission " +
	 * "    WHERE reg_no = ? AND ipd_admission_id = ?" + ")";
	 * 
	 * jdbcTemplate.query(sql, (ResultSet rs) -> {
	 * ipdData.setDeptid(rs.getString("dept_id"));
	 * ipdData.setDeptname(rs.getString("dept_name")); }, regno, ipdAdmid, regno,
	 * ipdAdmid); }
	 * 
	 * private void setPatientUnit(IpdPatientBasicDetailDto ipdData, String regno,
	 * String ipdAdmid) { String sql =
	 * "SELECT mas_unit.unit_id, mas_unit.unit_name " +
	 * "FROM mas_unit, unit_admission " +
	 * "WHERE mas_unit.unit_id = unit_admission.unit_id " +
	 * "AND unit_admission.reg_no = ? " + "AND unit_admission.ipd_admission_id = ? "
	 * + "AND unit_admission.admission_date = (" +
	 * "    SELECT max(admission_date) FROM unit_admission " +
	 * "    WHERE reg_no = ? AND ipd_admission_id = ?" + ")";
	 * 
	 * jdbcTemplate.query(sql, (ResultSet rs) -> {
	 * ipdData.setUnitid(rs.getString("unit_id"));
	 * ipdData.setUnitname(rs.getString("unit_name")); }, regno, ipdAdmid, regno,
	 * ipdAdmid); }
	 * 
	 * private void setPatientWard(IpdPatientBasicDetailDto ipdData, String regno,
	 * String ipdAdmid) { String sql =
	 * "SELECT mas_ward.ward_id, mas_ward.ward_name " +
	 * "FROM mas_ward, ward_admission " +
	 * "WHERE mas_ward.ward_id = ward_admission.ward_id " +
	 * "AND ward_admission.reg_no = ? " + "AND ward_admission.ipd_admission_id = ? "
	 * + "AND ward_admission.admission_date = (" +
	 * "    SELECT max(admission_date) FROM ward_admission " +
	 * "    WHERE reg_no = ? AND ipd_admission_id = ?" + ")";
	 * 
	 * jdbcTemplate.query(sql, (ResultSet rs) -> {
	 * ipdData.setWardid(rs.getString("ward_id"));
	 * ipdData.setWardname(rs.getString("ward_name"));
	 * ipdData.setWard_icu_cabin("W"); }, regno, ipdAdmid, regno, ipdAdmid); }
	 * 
	 * private void setPatientBed(IpdPatientBasicDetailDto ipdData, String regno,
	 * String ipdAdmid) { ipdData.setBedid("F"); ipdData.setBedno("F");
	 * 
	 * String sql = "SELECT mas_bed.bedid, mas_bed.bedno " +
	 * "FROM mas_bed, bed_occupancy " + "WHERE mas_bed.bedid = bed_occupancy.bedid "
	 * + "AND bed_occupancy.reg_no = ? " + "AND bed_occupancy.ipd_admission_id = ? "
	 * + "AND bed_occupancy.occupancydate = (" +
	 * "    SELECT max(occupancydate) FROM bed_occupancy " +
	 * "    WHERE reg_no = ? AND ipd_admission_id = ?" + ")";
	 * 
	 * jdbcTemplate.query(sql, (ResultSet rs) -> {
	 * ipdData.setBedid(rs.getString("bedid"));
	 * ipdData.setBedno(rs.getString("bedno")); setEntityDetails(ipdData,
	 * rs.getString("bedid")); }, regno, ipdAdmid, regno, ipdAdmid); }
	 * 
	 * private void setEntityDetails(IpdPatientBasicDetailDto ipdData, String bedid)
	 * { String sql = "SELECT entity, entityno, bedno FROM mas_bed WHERE bedid = ?";
	 * jdbcTemplate.query(sql, (ResultSet rs) -> {
	 * ipdData.setEntityType(rs.getString("entity"));
	 * ipdData.setEntityNo(rs.getString("entityno")); ipdData.setEntity("Bed No: " +
	 * rs.getString("entityno"));
	 * 
	 * if ("I".equalsIgnoreCase(ipdData.getEntityType())) { String icuSql =
	 * "SELECT icu_name FROM mas_icu WHERE icu_id = ?"; String icuName =
	 * jdbcTemplate.queryForObject(icuSql, String.class, ipdData.getEntityNo());
	 * ipdData.setEntity(icuName + "," + ipdData.getEntity());
	 * ipdData.setWard_icu_cabin("I"); } else if
	 * ("C".equalsIgnoreCase(ipdData.getEntityType())) { String cabinSql =
	 * "SELECT cabin_desc FROM mas_cabin WHERE cabin_id = ?"; String cabinDesc =
	 * jdbcTemplate.queryForObject(cabinSql, String.class, ipdData.getEntityNo());
	 * ipdData.setEntity(cabinDesc + "," + ipdData.getEntity());
	 * ipdData.setWard_icu_cabin("C"); } }, bedid); }
	 * 
	 * private void setPatientVisitDetails(IpdPatientBasicDetailDto ipdData, String
	 * regno, String patientid) { String sql =
	 * "SELECT p_age, p_disease FROM patient_visit_detail " +
	 * "WHERE reg_no = ? AND patient_id = ? " + "AND p_visit_no = (" +
	 * "    SELECT max(p_visit_no) FROM patient_visit_detail " +
	 * "    WHERE reg_no = ? AND patient_id = ?" + ")";
	 * 
	 * jdbcTemplate.query(sql, (ResultSet rs) -> {
	 * ipdData.setPage(rs.getString("p_age"));
	 * ipdData.setPdisease(rs.getString("p_disease")); }, regno, patientid, regno,
	 * patientid); }
	 * 
	 * private void setPatientReleaseCause(IpdPatientBasicDetailDto ipdData, String
	 * regno, String patientid) { String sql =
	 * "SELECT to_char(admission_date,'dd/MM/yyyy') as admission_date, " +
	 * "to_char(admission_time,'HH12:MI:SS AM') as admission_time, " +
	 * "to_char(release_date,'dd/MM/yyyy') as release_date, " +
	 * "release_cause, policecase " + "FROM ipd_patient_admission_detail " +
	 * "WHERE reg_no = ? AND ipd_admission_id = ?";
	 * 
	 * jdbcTemplate.query(sql, (ResultSet rs) -> {
	 * ipdData.setAdmDate(rs.getString("admission_date"));
	 * ipdData.setAdmTime(rs.getString("admission_time"));
	 * ipdData.setReleaseDate(rs.getString("release_date"));
	 * ipdData.setPoliceCase(rs.getString("policecase") != null ?
	 * rs.getString("policecase") : "N");
	 * 
	 * String relCause = rs.getString("release_cause"); if (relCause != null) {
	 * switch (relCause.toUpperCase()) { case "A":
	 * ipdData.setReleaseCause("Absconded"); break; case "B":
	 * ipdData.setReleaseCause("Denied Admission"); break; case "D":
	 * ipdData.setReleaseCause("Discharged"); break; case "E":
	 * ipdData.setReleaseCause("Expired"); break; case "L":
	 * ipdData.setReleaseCause("Left Against Medical Advice"); break; case "M":
	 * ipdData.setReleaseCause("Missing from IPD"); break; case "P":
	 * ipdData.setReleaseCause("Presently admitted in IPD"); break; case "R":
	 * ipdData.setReleaseCause("Discharged on Request"); break; case "T": ipdData.
	 * setReleaseCause("Transferred to Cabin/ICU or other Medical Dept/Ward/Unit");
	 * break; default: ipdData.setReleaseCause(relCause); } } }, regno, patientid);
	 * }
	 */

	private void setDeceasedata(IpdPatientBasicDetailDto ipdData, String regno, String ipdAdmid) {
		String sql = "SELECT to_char(death_date,'dd/MM/yyyy') as death_date, "
				+ "to_char(to_timestamp(death_time,'HH12:MI:SS AM'),'HH12:MI:SS AM') as death_time "
				+ "FROM ipd_patient_death_detail_temp WHERE reg_no='" + regno + "' AND ipd_admission_id=" + ipdAdmid;

		try {
			jdbcTemplate.query(sql, (ResultSet rs) -> {
				while (rs.next()) {
					ipdData.setDeceasedDate(rs.getString("death_date"));
					ipdData.setDeceasedTime(rs.getString("death_time"));
					ipdData.setAdmissionstatus("Deceased");
				}
				return null;
			});
		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		ipdData.setDeathCerificateStatus("not issued");
		String certSql = "SELECT COUNT(*) as cnt FROM ipd_patient_death_detail " + "WHERE reg_no='" + regno
				+ "' AND ipd_admission_id=" + ipdAdmid;

		try {
			Integer count = jdbcTemplate.queryForObject(certSql, Integer.class);
			if (count != null && count > 0) {
				ipdData.setDeathCerificateStatus("issued");
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
	}

	private void setPatientDepartment(IpdPatientBasicDetailDto ipdData, String regno, String ipdAdmid) {
		String sql = "SELECT mas_department.dept_id, mas_department.dept_name "
				+ "FROM mas_department, department_admission "
				+ "WHERE mas_department.dept_id = department_admission.dept_id " + "AND department_admission.reg_no='"
				+ regno + "' " + "AND department_admission.ipd_admission_id=" + ipdAdmid + " "
				+ "AND department_admission.admission_date = ("
				+ "    SELECT max(admission_date) FROM department_admission " + "    WHERE reg_no='" + regno
				+ "' AND ipd_admission_id=" + ipdAdmid + ")";

		try {
			jdbcTemplate.query(sql, (ResultSet rs) -> {
				while (rs.next()) {
					ipdData.setDeptid(rs.getString("dept_id"));
					ipdData.setDeptname(rs.getString("dept_name"));
				}
				return null;
			});
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
	}

	private void setPatientUnit(IpdPatientBasicDetailDto ipdData, String regno, String ipdAdmid) {
		String sql = "SELECT mas_unit.unit_id, mas_unit.unit_name " + "FROM mas_unit, unit_admission "
				+ "WHERE mas_unit.unit_id = unit_admission.unit_id " + "AND unit_admission.reg_no='" + regno + "' "
				+ "AND unit_admission.ipd_admission_id=" + ipdAdmid + " " + "AND unit_admission.admission_date = ("
				+ "    SELECT max(admission_date) FROM unit_admission " + "    WHERE reg_no='" + regno
				+ "' AND ipd_admission_id=" + ipdAdmid + ")";

		try {
			jdbcTemplate.query(sql, (ResultSet rs) -> {
				while (rs.next()) {
					ipdData.setUnitid(rs.getString("unit_id"));
					ipdData.setUnitname(rs.getString("unit_name"));
				}
				return null;
			});
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
	}

	private void setPatientWard(IpdPatientBasicDetailDto ipdData, String regno, String ipdAdmid) {
		String sql = "SELECT mas_ward.ward_id, mas_ward.ward_name " + "FROM mas_ward, ward_admission "
				+ "WHERE mas_ward.ward_id = ward_admission.ward_id " + "AND ward_admission.reg_no='" + regno + "' "
				+ "AND ward_admission.ipd_admission_id=" + ipdAdmid + " " + "AND ward_admission.admission_date = ("
				+ "    SELECT max(admission_date) FROM ward_admission " + "    WHERE reg_no='" + regno
				+ "' AND ipd_admission_id=" + ipdAdmid + ")";

		try {
			jdbcTemplate.query(sql, (ResultSet rs) -> {
				while (rs.next()) {
					ipdData.setWardid(rs.getString("ward_id"));
					ipdData.setWardname(rs.getString("ward_name"));
					ipdData.setWard_icu_cabin("W");
				}
				return null;
			});
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
	}

	private void setPatientBed(IpdPatientBasicDetailDto ipdData, String regno, String ipdAdmid) {
		ipdData.setBedid("F");
		ipdData.setBedno("F");

		String sql = "SELECT mas_bed.bedid, mas_bed.bedno " + "FROM mas_bed, bed_occupancy "
				+ "WHERE mas_bed.bedid = bed_occupancy.bedid " + "AND bed_occupancy.reg_no='" + regno + "' "
				+ "AND bed_occupancy.ipd_admission_id=" + ipdAdmid + " " + "AND bed_occupancy.occupancydate = ("
				+ "    SELECT max(occupancydate) FROM bed_occupancy " + "    WHERE reg_no='" + regno
				+ "' AND ipd_admission_id=" + ipdAdmid + ")";

		try {
			jdbcTemplate.query(sql, (ResultSet rs) -> {
				while (rs.next()) {
					ipdData.setBedid(rs.getString("bedid"));
					ipdData.setBedno(rs.getString("bedno"));
					setEntityDetails(ipdData, rs.getString("bedid"));
				}
				return null;
			});
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
	}

	private void setEntityDetails(IpdPatientBasicDetailDto ipdData, String bedid) {
		String sql = "SELECT entity, entityno, bedno FROM mas_bed WHERE bedid=" + bedid;

		try {
			jdbcTemplate.query(sql, (ResultSet rs) -> {
				while (rs.next()) {
					ipdData.setEntityType(rs.getString("entity"));
					ipdData.setEntityNo(rs.getString("entityno"));
					ipdData.setEntity("Bed No: " + rs.getString("entityno"));

					if ("I".equalsIgnoreCase(ipdData.getEntityType())) {
						String icuSql = "SELECT icu_name FROM mas_icu WHERE icu_id=" + ipdData.getEntityNo();
						String icuName = jdbcTemplate.queryForObject(icuSql, String.class);
						ipdData.setEntity(icuName + "," + ipdData.getEntity());
						ipdData.setWard_icu_cabin("I");
					} else if ("C".equalsIgnoreCase(ipdData.getEntityType())) {
						String cabinSql = "SELECT cabin_desc FROM mas_cabin WHERE cabin_id=" + ipdData.getEntityNo();
						String cabinDesc = jdbcTemplate.queryForObject(cabinSql, String.class);
						ipdData.setEntity(cabinDesc + "," + ipdData.getEntity());
						ipdData.setWard_icu_cabin("C");
					}
				}
				return null;
			});
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
	}

	private void setPatientVisitDetails(IpdPatientBasicDetailDto ipdData, String regno, String patientid) {
		String sql = "SELECT p_age, p_disease FROM patient_visit_detail " + "WHERE reg_no='" + regno
				+ "' AND patient_id=" + patientid + " " + "AND p_visit_no = ("
				+ "    SELECT max(p_visit_no) FROM patient_visit_detail " + "    WHERE reg_no='" + regno
				+ "' AND patient_id=" + patientid + ")";

		try {
			jdbcTemplate.query(sql, (ResultSet rs) -> {
				while (rs.next()) {
					ipdData.setPage(rs.getString("p_age"));
					ipdData.setPdisease(rs.getString("p_disease"));
				}
				return null;
			});
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
	}

	private void setPatientReleaseCause(IpdPatientBasicDetailDto ipdData, String regno, String patientid) {
		String sql = "SELECT to_char(admission_date,'dd/MM/yyyy') as admission_date, "
				+ "to_char(admission_time,'HH12:MI:SS AM') as admission_time, "
				+ "to_char(release_date,'dd/MM/yyyy') as release_date, " + "release_cause, policecase "
				+ "FROM ipd_patient_admission_detail " + "WHERE reg_no='" + regno + "' AND ipd_admission_id="
				+ patientid;

		try {
			jdbcTemplate.query(sql, (ResultSet rs) -> {
				while (rs.next()) {
					ipdData.setAdmDate(rs.getString("admission_date"));
					ipdData.setAdmTime(rs.getString("admission_time"));
					ipdData.setReleaseDate(rs.getString("release_date"));
					ipdData.setPoliceCase(rs.getString("policecase") != null ? rs.getString("policecase") : "N");

					String relCause = rs.getString("release_cause");
					if (relCause != null) {
						switch (relCause.toUpperCase()) {
						case "A":
							ipdData.setReleaseCause("Absconded");
							break;
						case "B":
							ipdData.setReleaseCause("Denied Admission");
							break;
						case "D":
							ipdData.setReleaseCause("Discharged");
							break;
						case "E":
							ipdData.setReleaseCause("Expired");
							break;
						case "L":
							ipdData.setReleaseCause("Left Against Medical Advice");
							break;
						case "M":
							ipdData.setReleaseCause("Missing from IPD");
							break;
						case "P":
							ipdData.setReleaseCause("Presently admitted in IPD");
							break;
						case "R":
							ipdData.setReleaseCause("Discharged on Request");
							break;
						case "T":
							ipdData.setReleaseCause("Transferred to Cabin/ICU or other Medical Dept/Ward/Unit");
							break;
						default:
							ipdData.setReleaseCause(relCause);
						}
					}
				}
				return null;
			});
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
	}
}
