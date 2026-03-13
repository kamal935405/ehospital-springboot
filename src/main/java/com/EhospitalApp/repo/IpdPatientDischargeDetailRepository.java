package com.EhospitalApp.repo;


import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.IpdPatientDischargeDetail;
import com.EhospitalApp.models.IpdPatientDischargeDetailId;

@Repository
public interface IpdPatientDischargeDetailRepository extends JpaRepository<IpdPatientDischargeDetail, IpdPatientDischargeDetailId> {

    @Query(value = "SELECT to_char(entrytime,'dd/MM/yyyy hh:mi:ss AM') as entrytime, " +
            "to_char(current_timestamp,'dd-MM-yyyy HH:MI AM') as today_dt, " +
            "get_emp_user_name(user_id_notify,:hospitalId) as user_id_notify, " +
            "get_emp_user_name(user_id,:hospitalId) as user_id, " +
            "reg_no, coalesce(dis_mo_name,'') as dis_mo_name, " +
            "coalesce(release_cause,'') as release_cause, " +
            "coalesce(ipd_admission_id_by_group,'') as ipd_admission_id_by_group, " +
            "coalesce(p_initial,'')||' '|| coalesce(p_fname,'')||' '|| coalesce(p_mname,'')||' '|| coalesce(p_lname,'') as p_name, " +
            "coalesce(dept_name,'') as dept_name, coalesce(sex_name,'') as sex_name, " +
            "coalesce(p_age,'') as p_age, coalesce(unit_name,'') as unit_name, " +
            "coalesce(ward_name,'') as ward_name, " +
            "coalesce(get_formatted_address_new(p_address),'') as addr, " +
            "to_char(dis_date,'dd/MM/yyyy') ||'  '||to_char(cast('1900-01-01 '|| dis_time as timestamp),'hh:mi:ss AM') as dis_time, " +
            "to_char(admission_date,'dd/MM/yyyy hh:mi:ss AM') as admission_date, " +
            "coalesce(p_mobile_no,'') as p_mobile_no, " +
            "coalesce(notify_doctor_name,'') as notify_doctor_name, " +
            "is_temp_id " + 
            "FROM ipd_patient_discharge_detail " +
            "WHERE reg_no = :regNo AND ipd_admission_id = :admId AND hospital_id = :hospitalId", nativeQuery = true)
    List<Object[]> findDischargeDetailsByRegNoAndAdmissionId(
            @Param("regNo") String regNo,
            @Param("admId") BigDecimal admId,
            @Param("hospitalId") Integer hospitalId);
    
    
    
    @Query(value = "SELECT discharge.get_discharge_summary_slip(?1, ?2, ?3, ?4)",
    	       nativeQuery = true)
    	String getDischargeSummarySlip(int hospitalId,
    	                               String regNo,
    	                               long admissionId,
    	                               int flag);

}
