package com.EhospitalApp.service;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;

import com.EhospitalApp.dto.ReceiptCoreProjection;
import com.EhospitalApp.dto.ReceiptData;
import com.EhospitalApp.dto.ReceiptDetailsProjection;
import com.EhospitalApp.dto.ReceiptRequest;
import com.EhospitalApp.models.PatientBillProjection;
import com.EhospitalApp.models.TranCounterReceipt;
import com.EhospitalApp.repo.TranCounterReceiptRepository;
import com.EhospitalApp.util.BarcodeGenerator;
import com.itextpdf.text.DocumentException;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

import org.thymeleaf.context.Context;
import io.jsonwebtoken.io.IOException;

@Service
public class BillingService {

	private final TranCounterReceiptRepository receiptRepository;
    private final TemplateEngine templateEngine;
    private final BarcodeGenerator barcodeGenerator; // Add this

    @Autowired
    public BillingService(TranCounterReceiptRepository receiptRepository,
                        TemplateEngine templateEngine,
                        BarcodeGenerator barcodeGenerator) { // Add this parameter
        this.receiptRepository = receiptRepository;
        this.templateEngine = templateEngine;
        this.barcodeGenerator = barcodeGenerator;
    }


	public List<PatientBillProjection> getPatientBills(String regNo, Long hospitalId) {
		return receiptRepository.findPatientBills(regNo, hospitalId);
	}

	 
	public ReceiptCoreProjection findReceiptDetails(ReceiptRequest request) {
		return receiptRepository.findReceiptDetailsForData(request.getReceiptNo(), request.getReceiptYear(),
				request.getHospitalId(), request.getCashBook());
	}
	
	
	
	
	public byte[] generateReceiptPdf(ReceiptData receiptData) {
        try {
           
            Context context = new Context();
            
            byte[] barcodeImage = barcodeGenerator.generateBarcodeImage(
                    receiptData.getRegNo().toString(), 
                    2,     // width
                    50,    // height
                    100    // resolution
                );
            
            // Add all receipt data to the context
            String base64Barcode = Base64.getEncoder().encodeToString(barcodeImage);

            
            context.setVariable("barcodeImage", "data:image/png;base64," + base64Barcode);
            context.setVariable("barcodeText", "ID: " + receiptData.getRegNo().toString());
            context.setVariable("hospitalName", receiptData.getHospitalName());
            context.setVariable("deptNo", receiptData.getDeptNo());
            context.setVariable("accounts", receiptData.getAccounts());
            context.setVariable("patientName", receiptData.getPatientName());
            context.setVariable("patientAge", receiptData.getPatientAge());
            context.setVariable("patientDetails", receiptData.getPatientDetails());
            context.setVariable("items", receiptData.getItems());
            context.setVariable("printDate", receiptData.getPrintDate());
            context.setVariable("posInfo", receiptData.getPosInfo());
            context.setVariable("totalGst", receiptData.getTotalGst());
            context.setVariable("totalAmount", receiptData.getTotalAmount());
            context.setVariable("amountInWords", receiptData.getAmountInWords());
            context.setVariable("signature", receiptData.getSignature());
            context.setVariable("receiptNo", receiptData.getReceiptNo());
            context.setVariable("billType", receiptData.getBillType());
            context.setVariable("paymentMode", receiptData.getPaymentMode());
            context.setVariable("paymentDetails", receiptData.getPaymentDetails());
            context.setVariable("remarks", receiptData.getRemarks());
            context.setVariable("fileNo", receiptData.getFileNo());
            context.setVariable("depositerName", receiptData.getDepositerName());
            context.setVariable("admBedNo", receiptData.getAdmBedNo());
            context.setVariable("npcitransid", receiptData.getNpcitransid());
            context.setVariable("onlineTranId", receiptData.getOnlineTranId());
            context.setVariable("paymentRefNo", receiptData.getPaymentRefNo());
            context.setVariable("paymentRefRemarks", receiptData.getPaymentRefRemarks());
            context.setVariable("originalReceiptNo", receiptData.getOriginalReceiptNo());
            context.setVariable("receiptDate", receiptData.getReceiptDate());
            //context.setVariable("watermarkLogo", toBase64DataUri("src/main/resources/static/images/aiims_watermark_7%.png", "png"));

            context.setVariable(
            	    "watermarkLogo",
            	    toBase64DataUri("static/images/aiims_watermark_7%.png", "png")
            	);

            
            // Process Thymeleaf template
            String htmlContent = templateEngine.process("receipt-template.html", context);

            // Generate PDF using Flying Saucer with PdfRendererBuilder
            try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
                PdfRendererBuilder builder = new PdfRendererBuilder();
                builder.useFastMode();
                builder.withHtmlContent(htmlContent, null);
                builder.toStream(outputStream);
                builder.run();
                
                return outputStream.toByteArray();
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate PDF", e);
        }
        
        
    }
	
	/*
	 * public String toBase64DataUri(String filePath, String type) throws
	 * IOException, java.io.IOException { if (filePath == null ||
	 * filePath.isBlank()) return ""; byte[] imageBytes =
	 * Files.readAllBytes(Paths.get(filePath)); String base64 =
	 * Base64.getEncoder().encodeToString(imageBytes); return "data:image/" + type +
	 * ";base64," + base64; }
	 */
	
	
	public String toBase64DataUri(String resourcePath, String type) throws IOException, java.io.IOException {
	    if (resourcePath == null || resourcePath.isBlank()) {
	        return "";
	    }

	    // Load from classpath (e.g., /static/images/aiims_watermark_7%.png)
	    ClassPathResource resource = new ClassPathResource(resourcePath);

	    try (InputStream inputStream = resource.getInputStream()) {
	        byte[] imageBytes = inputStream.readAllBytes();
	        String base64 = Base64.getEncoder().encodeToString(imageBytes);
	        return "data:image/" + type + ";base64," + base64;
	    }
	}


}
