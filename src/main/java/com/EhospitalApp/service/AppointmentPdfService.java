package com.EhospitalApp.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.Base64;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.util.FileCopyUtils;
import org.thymeleaf.TemplateEngine;
import com.EhospitalApp.models.AppointmentRequestMainTable;
import com.EhospitalApp.repo.DepartmentsRepository;
import com.EhospitalApp.util.BarcodeQrUtil;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

import org.thymeleaf.context.Context;

@Service
public class AppointmentPdfService {

	private final TemplateEngine templateEngine;
	
	private final BarcodeQrUtil barcodeQrUtil;
	
	private final DepartmentsRepository departmentRepo;
	
	private final RoomLocationService roomlocationService;

	public AppointmentPdfService(TemplateEngine templateEngine,BarcodeQrUtil barcodeQrUtil,RoomLocationService roomlocationService,DepartmentsRepository departmentRepo) {
		this.templateEngine = templateEngine;
		this.barcodeQrUtil=barcodeQrUtil;
		this.roomlocationService=roomlocationService;
		this.departmentRepo=departmentRepo;
	}

	public ByteArrayInputStream generatePdf(AppointmentRequestMainTable req) {
		
		
		try {
			
				Context ctx = new Context();
	            String appointmentNumber = req.getAppointmentId() != null ? req.getAppointmentId().toPlainString() : "";
	          
	            
	            
	            String deptName = departmentRepo.getDeptName(4, req.getDeptId().intValue());
	            
	            String age = req.getpAge();
	            
	            
	            String barcodeBase64 = BarcodeQrUtil.generateBarcodeBase64(appointmentNumber, 250, 48);
	            String qrBase64 = BarcodeQrUtil.generateQrBase64(appointmentNumber, 120);
	            
	            
	            String appointmentDateFormatted = "";
	            if (req.getAppDate() != null) {
	                DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	                appointmentDateFormatted = req.getAppDate().toString();
	                if (req.getAppTime() != null) {
	                    DateTimeFormatter tf = DateTimeFormatter.ofPattern("hh.mm a");
	                    appointmentDateFormatted = req.getAppDate().format(df) + " (" + req.getAppTime().format(tf) + ")";
	                }
	            }
	            
	            String contactHtml = "";
	            if (req.getMobileNo() != null) contactHtml += "<strong>Mobile No. :</strong> " + req.getMobileNo() + "<br/>";
	            if (req.getEmail() != null) contactHtml += "<strong>E-Mail Id :</strong> <small>" + req.getEmail() + "</small>";
	            
	            
	         // reporting place example. Replace by real field if you have it.
	            
	           String roomLocation = roomlocationService.getRoomLocation(4, req.getPatRoomId());
	            
	           String reportingPlace = roomLocation != null ? roomLocation : "";
	           
	            ctx.setVariable("barcodeBase64", barcodeBase64);
	            ctx.setVariable("qrBase64", qrBase64);
	            ctx.setVariable("appointmentNumber", appointmentNumber);
	            ctx.setVariable("departmentName", deptName);
	            ctx.setVariable("appointmentDateFormatted", appointmentDateFormatted);
	            String rawName = req.getPatientName();
	            String cleanName = rawName.replace("^", " ").replaceAll("\\s+", " ").trim();
	            ctx.setVariable("patientName", cleanName);

	            ctx.setVariable("gender", req.getGender() != null ? (req.getGender() == 1 ? "Male" : "Female") : "");
	            ctx.setVariable("age", age); 
	            ctx.setVariable("contactHtml", contactHtml);
	            ctx.setVariable("requestMode", req.getReqMode());
	            ctx.setVariable("uhid", req.getRegNo()); 
	            ctx.setVariable("requestDate", req.getReqDate() != null ? req.getReqDate().toString() : "");
	            ctx.setVariable("reportingPlace", reportingPlace);
	            ctx.setVariable("aiimsLogo", 
	            	    toBase64DataUri("static/images/aiims_logo.png", "png")
	            	);
	            ctx.setVariable(
	            	    "watermarkLogo",
	            	    toBase64DataUri("static/images/aiims_watermark_7%.png", "png")
	            	);


	            
	            String html = templateEngine.process("appointment_pdf", ctx);

	            // convert to PDF
	            try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
	                PdfRendererBuilder builder = new PdfRendererBuilder();
	                builder.useFastMode();
	                builder.withHtmlContent(html, null);
	                builder.toStream(os);
	                builder.run();
	                return new ByteArrayInputStream(os.toByteArray());
	            }
	            
			
		}catch(Exception e) {
			throw new RuntimeException("PDF generation failed", e);
			
		}
		
		
		
		
	}
	
	private String toBase64DataUri(String path, String type) throws IOException {
	    ClassPathResource imgFile = new ClassPathResource(path);
	    byte[] imageBytes = FileCopyUtils.copyToByteArray(imgFile.getInputStream());
	    return "data:image/" + type + ";base64," +
	           Base64.getEncoder().encodeToString(imageBytes);
	}


}
