package com.EhospitalApp.repo;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.dto.BillDetailsProjection;
import com.EhospitalApp.models.BillDetails;
import com.EhospitalApp.models.BillDetailsId;

@Repository
public interface BillDetailsRepository extends JpaRepository<BillDetails, BillDetailsId>{
	
	
	@Query(value = """
		    SELECT 
		        gst_applicable_amount as gstApplicableAmount, 
		        COALESCE(gst_amount, 0) as gstAmount,
		        gst_percentage as gstPercentage,
		        test_id as testId,
		        CASE 
		            WHEN test_name IS NULL THEN COALESCE(get_test_name(test_id, :hospitalId), '') 
		            ELSE test_name 
		        END as testName,
		        CASE 
		            WHEN sub_test_name IS NULL THEN COALESCE(get_sub_test_name(test_id, sub_test_id, :hospitalId), '') 
		            ELSE sub_test_name 
		        END as serviceName,
		        qtn as quantity,
		        charge_per_subtest as rate,
		        gross,
		        discount_amount as discountAmount,
		        net,
		        exempt_rate as exemptRate,
		        exemp_amount as exemptAmount
		    FROM billing.tran_bill_details
		    WHERE receipt_no = :receiptNo
		    AND receipt_year = :receiptYear
		    AND hospital_id = :hospitalId 
		    AND cash_book = :cashBook
		    """, nativeQuery = true)
		List<BillDetailsProjection> findBillDetailsByReceipt(
		        @Param("receiptNo") BigDecimal receiptNo,
		        @Param("receiptYear") Integer receiptYear,
		        @Param("hospitalId") Integer hospitalId,
		        @Param("cashBook") String cashBook);

}
