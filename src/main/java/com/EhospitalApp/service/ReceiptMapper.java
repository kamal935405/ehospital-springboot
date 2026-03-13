package com.EhospitalApp.service;

import java.math.BigDecimal;
import java.security.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EhospitalApp.dto.BillDetailsProjection;
import com.EhospitalApp.dto.ReceiptCoreProjection;
import com.EhospitalApp.dto.ReceiptData;
import com.EhospitalApp.dto.ReceiptItem;
import com.EhospitalApp.util.AmountToWordsConverter;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Service
public class ReceiptMapper {

	
	private static final DateTimeFormatter DATE_FORMATTER = 
	        DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm:ss a");
	
	
	public ReceiptData mapToReceiptData(ReceiptCoreProjection receipt, List<BillDetailsProjection> billDetails) {
        ReceiptData receiptData = new ReceiptData();
        
        // Basic Information
        mapBasicInfo(receiptData, receipt);
        
        // Patient Information
        mapPatientInfo(receiptData, receipt);
        
        // Receipt Identification
        mapReceiptIdentification(receiptData, receipt);
        
        // Payment Information
        mapPaymentInfo(receiptData, receipt);
        
        // Additional Fields
        mapAdditionalFields(receiptData, receipt);
        
        // Map Bill Items
        receiptData.setItems(mapToReceiptItems(billDetails));
        
        // Set current print date
        receiptData.setPrintDate(getCurrentFormattedDate());
        
        //set registration number 
        receiptData.setRegNo(receipt.getRegNo()); 
        
        //set receipt date 
        String formattedDate = receipt.getReceiptDate() != null 
        	    ? DateTimeFormatter.ofPattern("dd-MM-yyyy")
        	                      .format(receipt.getReceiptDate().atZone(ZoneId.systemDefault()))
        	    : null;
        receiptData.setReceiptDate(formattedDate);
        
        
        
        return receiptData;
    }
	
	
	private void mapBasicInfo(ReceiptData receiptData, ReceiptCoreProjection receipt) {
        receiptData.setDeptNo(toStringOrEmpty(receipt.getDeptRegNo()));
        
       
        
        
        
        receiptData.setAccounts(formatCashBookAndReceipt(
        	    receipt.getCashBook(), 
        	    formatReceiptNumber(receipt.getReceiptNo(), receipt.getReceiptYear())
        	));
        //receiptData.setAccounts(formatAccounts(receipt.getBillingSubCategory()));
    }

    private void mapPatientInfo(ReceiptData receiptData, ReceiptCoreProjection receipt) {
        receiptData.setPatientName(toStringOrEmpty(receipt.getPatientName()));
        receiptData.setPatientAge(toStringOrEmpty(receipt.getPatientAge()));
        receiptData.setPatientDetails(formatPatientDetails(
            receipt.getPatientName(),
            receipt.getPatientAge(),
            receipt.getPatientAddress()
        ));
    }

    private void mapReceiptIdentification(ReceiptData receiptData, ReceiptCoreProjection receipt) {
        receiptData.setReceiptNo(formatReceiptNumber(receipt.getReceiptNo(), receipt.getReceiptYear()));
        receiptData.setBillType(toStringOrEmpty(receipt.getBillType()));
    }

    private void mapPaymentInfo(ReceiptData receiptData, ReceiptCoreProjection receipt) {
        receiptData.setPaymentMode(toStringOrEmpty(receipt.getPaymentMode()));
        receiptData.setPaymentDetails(formatPaymentDetails(receipt.getPaymentDetails(), receipt.getPaymentMode()));
        receiptData.setPosInfo(formatPosInfo(receipt.getPaymentRefNo(), receipt.getOnlineTranId()));
        receiptData.setTotalGst(formatCurrency(receipt.getGstAmount()));
        receiptData.setTotalAmount(formatCurrency(Math.abs(receipt.getNet())));
        // Uncomment if you have the converter
         receiptData.setAmountInWords(AmountToWordsConverter.convert(
             new BigDecimal(Math.abs(receipt.getNet() != null ? receipt.getNet() : 0.0))));
    }

    private void mapAdditionalFields(ReceiptData receiptData, ReceiptCoreProjection receipt) {
        receiptData.setFileNo(toStringOrEmpty(receipt.getFileNo()));
        receiptData.setDepositerName(toStringOrEmpty(receipt.getDepositerName()));
        receiptData.setAdmBedNo(toStringOrEmpty(receipt.getAdmBedNo()));
        receiptData.setNpcitransid(toStringOrEmpty(receipt.getNpcitransid()));
        receiptData.setOnlineTranId(toStringOrEmpty(receipt.getOnlineTranId()));
        receiptData.setPaymentRefNo(toStringOrEmpty(receipt.getPaymentRefNo()));
        receiptData.setPaymentRefRemarks(toStringOrEmpty(receipt.getPaymentRefRemarks()));
        receiptData.setOriginalReceiptNo(toStringOrEmpty(receipt.getOriginalReceiptNo()));
        receiptData.setRemarks(toStringOrEmpty(receipt.getRemarks()));
    }

    private List<ReceiptItem> mapToReceiptItems(List<BillDetailsProjection> billDetails) {
        return billDetails.stream()
            .map(this::mapToReceiptItem)
            .collect(Collectors.toList());
    }

    private ReceiptItem mapToReceiptItem(BillDetailsProjection item) {
        ReceiptItem receiptItem = new ReceiptItem();
        String combinedName = "";
        if (item.getTestName() != null && !item.getTestName().isEmpty()) {
            combinedName = item.getTestName();
            if (item.getServiceName() != null && !item.getServiceName().isEmpty()) {
                combinedName += " - " + item.getServiceName();
            }
        } else {
            combinedName = toStringOrEmpty(item.getServiceName());
        }
        
        receiptItem.setServiceName(combinedName);
        receiptItem.setQuantity(formatQuantity(item.getQuantity()));
        receiptItem.setRate(formatCurrency(item.getRate()));
        receiptItem.setGst(formatCurrency(item.getGstAmount()));
        receiptItem.setNetAmount(formatCurrency(item.getNet()));
        return receiptItem;
    }

    // Helper methods
    private String formatReceiptNumber(BigDecimal receiptNo, Integer receiptYear) {
        return (receiptNo != null ? receiptNo.toString() : "") + 
               "/" + 
               (receiptYear != null ? receiptYear.toString() : "");
    }

    private String formatPatientDetails(String name, String age, String address) {
        return String.join(", ", 
            toStringOrEmpty(name),
            toStringOrEmpty(age),
            toStringOrEmpty(address)
        );
    }

    private String formatPaymentDetails(String paymentDetails, String paymentMode) {
        return paymentDetails != null ? 
            paymentDetails : 
            "Payment Mode: " + toStringOrEmpty(paymentMode);
    }

    private String formatPosInfo(String paymentRefNo, String onlineTranId) {
        return String.format("POS: %s | Order. Id: %s", 
            toStringOrEmpty(paymentRefNo),
            toStringOrEmpty(onlineTranId)
        );
    }


    private String formatCurrency(Double amount) {
        return String.format("%.2f", amount != null ? amount : 0.0);
    }

    private String formatQuantity(Double quantity) {
        return String.format("%.0f", quantity != null ? quantity : 0);
    }

    private String toStringOrEmpty(Object value) {
        return value != null ? value.toString() : "";
    }

    private String getCurrentFormattedDate() {
        return LocalDateTime.now().format(DATE_FORMATTER);
    }
    
    private String formatCashBookAndReceipt(String cashBook, String receiptNo) {
        String formatted = "";
        
        if (cashBook != null && !cashBook.trim().isEmpty()) {
            formatted = cashBook;
        }
        
        if (receiptNo != null) {
            if (!formatted.isEmpty()) {
                formatted += "/";
            }
            formatted += receiptNo.toString();
        }
        
        return formatted.isEmpty() ? "" : formatted;
    }

	/*
	 * public ReceiptData mapToReceiptData(ReceiptCoreProjection receipt,
	 * List<ReceiptItemProjection> items) { ReceiptData receiptData = new
	 * ReceiptData();
	 * 
	 * // Get hospital and department info // Hospital hospital =
	 * hospitalRepository.findById(hospitalId).orElse(new Hospital()); // Department
	 * department = departmentRepository.findByHospitalId(hospitalId).orElse(new
	 * Department());
	 * 
	 * // Basic info //receiptData.setHospitalName(hospital.getName());
	 * receiptData.setDeptNo(receipt.getDeptRegNo() != null ?
	 * receipt.getDeptRegNo().toString() : ""); receiptData.setAccounts("ACCOUNTS: "
	 * + (receipt.getBillingSubCategory() != null ? receipt.getBillingSubCategory()
	 * : "")); receiptData.setPatientName(receipt.getPatientName());
	 * receiptData.setPatientAge(receipt.getPatientAge());
	 * receiptData.setPatientDetails(getPatientDetails(receipt));
	 * 
	 * // Receipt identification receiptData.setReceiptNo(receipt.getReceiptNo() +
	 * "/" + receipt.getReceiptYear());
	 * receiptData.setBillType(receipt.getBillType());
	 * 
	 * // Payment info receiptData.setPaymentMode(receipt.getPaymentMode());
	 * receiptData.setPaymentDetails(formatPaymentDetails(receipt));
	 * receiptData.setPosInfo(formatPosInfo(receipt));
	 * receiptData.setTotalGst(String.format("%.2f", receipt.getGstAmount() != null
	 * ? receipt.getGstAmount() : 0.0));
	 * receiptData.setTotalAmount(String.format("%.2f", receipt.getNet() != null ?
	 * Math.abs(receipt.getNet()) : 0.0)); //
	 * receiptData.setAmountInWords(AmountToWordsConverter.convert( // new
	 * BigDecimal(Math.abs(receipt.getNet() != null ? receipt.getNet() : 0.0))));
	 * 
	 * // Additional fields receiptData.setFileNo(receipt.getFileNo());
	 * receiptData.setDepositerName(receipt.getDepositerName());
	 * receiptData.setAdmBedNo(receipt.getAdmBedNo());
	 * receiptData.setNpcitransid(receipt.getNpcitransid());
	 * receiptData.setOnlineTranId(receipt.getOnlineTranId());
	 * receiptData.setPaymentRefNo(receipt.getPaymentRefNo());
	 * receiptData.setPaymentRefRemarks(receipt.getPaymentRefRemarks());
	 * receiptData.setOriginalReceiptNo(receipt.getOriginalReceiptNo());
	 * receiptData.setRemarks(receipt.getRemarks());
	 * 
	 * // Map items receiptData.setItems(mapToReceiptItems(items));
	 * 
	 * // Current date for printing
	 * receiptData.setPrintDate(DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm:ss a"
	 * ).format(LocalDateTime.now()));
	 * 
	 * return receiptData; }
	 */

	/*
	 * private List<ReceiptItem> mapToReceiptItems(List<ReceiptItemProjection>
	 * items) { return items.stream() .map(item -> { ReceiptItem receiptItem = new
	 * ReceiptItem(); receiptItem.setServiceName(item.getServiceName());
	 * receiptItem.setQuantity(item.getQuantity().toString());
	 * receiptItem.setRate(String.format("%.2f", item.getRate()));
	 * receiptItem.setGst(String.format("%.2f", item.getGst()));
	 * receiptItem.setNetAmount(String.format("%.2f", item.getAmount())); return
	 * receiptItem; }) .collect(Collectors.toList()); }
	 * 
	 * 
	 * private String getPatientDetails(ReceiptCoreProjection receipt) { return
	 * String.format("%s, %s, %s", receipt.getPatientName(),
	 * receipt.getPatientAge(), receipt.getPatientAddress()); }
	 * 
	 * private String formatPaymentDetails(ReceiptCoreProjection receipt) { return
	 * receipt.getPaymentDetails() != null ? receipt.getPaymentDetails() :
	 * "Payment Mode: " + receipt.getPaymentMode(); }
	 * 
	 * private String formatPosInfo(ReceiptCoreProjection receipt) { return
	 * String.format("POS: %s | Terminal: %s", receipt.getPaymentRefNo() != null ?
	 * receipt.getPaymentRefNo() : "N/A", receipt.getOnlineTranId() != null ?
	 * receipt.getOnlineTranId() : "N/A"); }
	 */

 
}
