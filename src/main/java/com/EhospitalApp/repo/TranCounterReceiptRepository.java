package com.EhospitalApp.repo;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.EhospitalApp.dto.ReceiptCoreProjection;
import com.EhospitalApp.dto.ReceiptDetailsProjection;
import com.EhospitalApp.models.PatientBillProjection;
import com.EhospitalApp.models.TranCounterReceipt;

@Repository
public interface TranCounterReceiptRepository extends JpaRepository<TranCounterReceipt, Long>{
	
	@Query("SELECT " +
		       "CONCAT(CAST(t.receiptNo AS string), '/', CAST(t.receiptYear AS string)) as receiptNumber, " +
		       "t.patientCategory as patientCategory, " +
		       "t.cashBook as cashBook, " +
		       "t.regNo as regNo, " +
		       "t.patientName as patientName, " +
		       "FUNCTION('to_char', t.receiptDate, 'DD/MM/YYYY') as receiptDate, " +
		       "t.net as net, " +
		       "t.billType as billType, " +
		       "t.creditAmount as creditAmount, " +
		       "t.accountSattleId as accountSattleId " +
		       "FROM TranCounterReceipt t " +
		       "WHERE COALESCE(t.isCancel, 'N') <> 'Y' " +
		       "AND t.regNo = :regNo AND t.hospitalId = :hospitalId " +
		       "ORDER BY t.receiptNo, t.receiptYear")
		List<PatientBillProjection> findPatientBills(@Param("regNo") String regNo, @Param("hospitalId") Long hospitalId);

	
	
		/*
		 * @Query(value = """ SELECT r.receipt_no as receiptNo, r.receipt_year as
		 * receiptYear, r.cash_book as cashBook, r.reg_no as regNo, r.patient_name as
		 * patientName, r.patient_age as patientAge, r.patient_address as
		 * patientAddress, r.payement_mode as paymentMode, r.payement_detail as
		 * paymentDetails, r.remarks, r.file_no as fileNo, r.depositer_name as
		 * depositerName, r.adm_bed_no as admBedNo, r.npcitransid, r.online_tran_id as
		 * onlineTranId, r.payment_ref_no as paymentRefNo, r.payment_ref_remarks as
		 * paymentRefRemarks, r.original_receiptno as originalReceiptno, r.net,
		 * r.gst_amount as gstAmount FROM billing.tran_counter_receipt r WHERE
		 * r.receipt_no = :receiptNo AND r.receipt_year = :receiptYear AND r.hospital_id
		 * = :hospitalId AND r.cash_book = :cashBook""", nativeQuery = true)
		 * ReceiptDetailsProjection findReceiptDetailsForData(
		 * 
		 * @Param("receiptNo") BigDecimal receiptNo,
		 * 
		 * @Param("receiptYear") Integer receiptYear,
		 * 
		 * @Param("hospitalId") Integer hospitalId,
		 * 
		 * @Param("cashBook") String cashBook);
		 */
	
	
	@Query(value = """
	        SELECT 
	            r.receipt_no as receiptNo,
	            r.receipt_year as receiptYear,
	            r.cash_book as cashBook,
	            r.reg_no as regNo,
	            r.receipt_date as receiptDate,
	            r.patient_name as patientName,
	            r.patient_age as patientAge,
	            r.patient_sex as patientSex,
	            r.patient_address as patientAddress,
	            r.payement_mode as paymentMode,
	            r.payement_detail as paymentDetails,
	            r.remarks,
	            r.file_no as fileNo,
	            r.depositer_name as depositerName,
	            r.adm_bed_no as admBedNo,
	            r.npcitransid,
	            r.online_tran_id as onlineTranId,
	            r.payment_ref_no as paymentRefNo,
	            r.payment_ref_remarks as paymentRefRemarks,
	            r.original_receiptno as originalReceiptNo,
	            r.net,
	            r.gst_amount as gstAmount,
	            r.bill_type as billType,
	            r.billing_sub_categoty as billingSubCategory,
	            r.dept_reg_no as deptRegNo,
	            r.adm_bed_no as admBedNo
	        FROM billing.tran_counter_receipt r
	        WHERE r.receipt_no = :receiptNo
	        AND r.receipt_year = :receiptYear
	        AND r.hospital_id = :hospitalId
	        AND r.cash_book = :cashBook""", 
	        nativeQuery = true)
	    ReceiptCoreProjection findReceiptDetailsForData(
	            @Param("receiptNo") BigDecimal receiptNo,
	            @Param("receiptYear") Integer receiptYear,
	            @Param("hospitalId") Integer hospitalId,
	            @Param("cashBook") String cashBook);



	

}
