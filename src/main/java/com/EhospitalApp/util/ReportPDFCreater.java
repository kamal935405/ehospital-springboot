package com.EhospitalApp.util;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.math.BigDecimal;
import java.net.URL;
import java.util.Map;
import java.awt.Graphics2D;

import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.stereotype.Component;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;
import com.itextpdf.text.pdf.draw.VerticalPositionMark;
import com.itextpdf.tool.xml.XMLWorkerHelper;

@Component
public class ReportPDFCreater {

	public byte[] genarateLabReportpdfModified(Map<String, Object> lab_data_complete)
			throws FileNotFoundException, IOException {

		byte[] pdf = null;
		Font bfBold14 = new Font(FontFamily.TIMES_ROMAN, 14.0F, 1, new BaseColor(0, 0, 0));
		Font bfBold12 = new Font(FontFamily.TIMES_ROMAN, 12.0F, 1, new BaseColor(0, 0, 0));
		Font bf14 = new Font(FontFamily.TIMES_ROMAN, 14.0F);
		Font bf10 = new Font(FontFamily.TIMES_ROMAN, 10.0F);
		Font fo11 = new Font(FontFamily.TIMES_ROMAN, 11.0F);
		Font bold10 = new Font(FontFamily.TIMES_ROMAN, 10.0F, 1);
		Font bold11 = new Font(FontFamily.TIMES_ROMAN, 11.0F, 1);
		new Font(FontFamily.UNDEFINED, 5.0F, 2);
		Font fontColor11 = new Font(FontFamily.TIMES_ROMAN, 11.0F);
		fontColor11.setColor(BaseColor.RED);
		long serialVersionUID = 1L;
		
		
		// Variables from legacy code
        String wardName = "";
        String regNoPdf = "";
        String patientNamePdf = "";
        String dailySamplenoStr = "";
        String sampleTypeDesc = "";
        String labRsult = "";
        String age = "";
        String unit = "";
        String hospitalName = "";
        String address1 = "";
        String address2 = "";
        String regDate = "";
        String deptName = "";
        String unitInCharge = "";
        String sampleReceiveTime = "";
        String pSex = "";
        String mobile_no = "";
        String packTestName = "";
        int prevPkgTestId = 0;
        int prevPkgSubTestId = 0;
        String template_caption = "";
        JSONArray arrObsSubTemplate = null;
        JSONObject objObsSubTemplate = null;
        JSONArray arrNormalRangeIndication = null;
        JSONObject objNormalRangeIndication = null;
        String[] patAgeArr = null;
        //ReportCommonMethod objLRPDFCommon = null;
        String txtnormalRangeStr = "";
        String tempRange = "";
        String splRemarks = "";
        String genStr = "";
        boolean withOutTemplateExist = false;
        String labCentreName = "";
        boolean isExidNormalRange = false;
        String collectionDate = "";
        String reportDate = "";
        String mrd_no = "";
        String p_file_position = "";
        String srf_id = "";
        String lab_reference_no = "";
        String requi_date = "";
        String entrydate = "";
        String order_by_name = "";
        String labName = "";
        String certificate_no = "";
        String pin = "";
        String entryByName = "";
        String verifiedByName = "";
        String verifyby = "";
        boolean splitCount = false;

		try {
			
			 ByteArrayOutputStream baos = new ByteArrayOutputStream();
			 Document doc = new Document(PageSize.A4, 20.0F, 20.0F, 30.0F, 30.0F);
	         PdfWriter writer = PdfWriter.getInstance(doc, baos);
	         PdfPTable table2 = new PdfPTable(14);
	         table2.setWidthPercentage(100.0F);
	         
				// Convert Map to JSON for easier processing (similar to legacy code)
				JSONObject abc = new JSONObject(lab_data_complete);
				Map<String, Object> clinicalDetailsMap = (Map<String, Object>) lab_data_complete.get("ClinicalDetails");
				JSONObject objClinicalDetails = new JSONObject(clinicalDetailsMap);

				Map<String, Object> detailsMap = (Map<String, Object>) lab_data_complete.get("Details");
				JSONObject rec = new JSONObject(detailsMap);
	        
	         
				// Extract clinical details
				regNoPdf             = objClinicalDetails.optString("reg_no", "");
				patientNamePdf       = objClinicalDetails.optString("patient_name", "");
				dailySamplenoStr     = objClinicalDetails.optString("daily_sampleno_str", "");
				sampleTypeDesc       = objClinicalDetails.optString("sample_type_desc", "");
				age                  = objClinicalDetails.optString("age", "");
				unit                 = objClinicalDetails.optString("unit", "");

				int hospitalId = 4;

				hospitalName         = objClinicalDetails.optString("hospital_name", "");
				address1             = objClinicalDetails.optString("address1", "");
				address2             = objClinicalDetails.optString("address2", "");
				pin                  = objClinicalDetails.optString("pin", "");
				wardName             = objClinicalDetails.optString("ward_name", "");
				regDate              = objClinicalDetails.optString("reg_date", "");
				deptName             = objClinicalDetails.optString("dept_name", "");
				unitInCharge         = objClinicalDetails.optString("unit_incharge", "");
				sampleReceiveTime    = objClinicalDetails.optString("sample_received_time", "");
				pSex                 = objClinicalDetails.optString("psex", "");
				labCentreName        = objClinicalDetails.optString("lab_sub_centre", "");
				reportDate           = objClinicalDetails.optString("reportdate", "");
				collectionDate       = objClinicalDetails.optString("collection_date", "");
				mobile_no            = objClinicalDetails.optString("mobile_no", "");
				p_file_position      = objClinicalDetails.optString("p_file_position", "");
				mrd_no               = objClinicalDetails.optString("mrd_no", "");
				lab_reference_no     = objClinicalDetails.optString("lab_reference_no", "");
				srf_id               = objClinicalDetails.optString("srf_id", "");
				labName              = objClinicalDetails.optString("labName", "");

				Object labIdObj = objClinicalDetails.opt("lab_id");

				int lab_id;
				if (labIdObj instanceof Number) {
				    lab_id = ((Number) labIdObj).intValue();
				} else if (labIdObj instanceof String && !((String) labIdObj).isEmpty()) {
				    lab_id = Integer.parseInt((String) labIdObj);
				} else {
				    lab_id = 0;
				}

	            // Extract details from the single record
	            requi_date = rec.optString("requi_date","");
	            entrydate = rec.optString("entrydate","");
	            order_by_name = rec.optString("order_by_name","");
	            entryByName = rec.optString("entryBy");
	            verifiedByName = rec.optString("verifiedByName","");
	            verifyby = rec.optString("verifyby","");
	            packTestName = rec.optString("package_name", "");
	            
	         // Start document creation (similar to legacy code for i==0)
	            doc.addAuthor("ehospital");
	            doc.addCreationDate();
	            doc.addProducer();
	            doc.addCreator("ehospital");
	            doc.addTitle("e-Hospital LabReport");
	            doc.open();
	            
	            URL logoUrl = getClass().getResource("/static/images/aiims_logo.png");

	         // Create a table with 2 columns for logo and headers
	         PdfPTable headerTableHeader = new PdfPTable(2);
	         headerTableHeader.setWidthPercentage(100f);
	         headerTableHeader.setSpacingBefore(10f);
	         headerTableHeader.setSpacingAfter(10f);

	         // Set column widths: 30% for logo, 70% for headers
	         float[] columnWidths = {20f, 70f};
	         headerTableHeader.setWidths(columnWidths);

	         // ====== COLUMN 1: LOGO BOX ======
	         PdfPCell logoCell = new PdfPCell();
	         logoCell.setBorder(PdfPCell.BOX); // Box border
	         logoCell.setBorderWidth(1f);
	         logoCell.setBorderColor(BaseColor.BLACK);
	         logoCell.setPadding(10f);
	         logoCell.setHorizontalAlignment(Element.ALIGN_CENTER);
	         logoCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
	         logoCell.setMinimumHeight(120f); // Fixed height for box

	         if (logoUrl != null) {
	             try {
	                 Image img = Image.getInstance(logoUrl);
	                 img.scaleAbsolute(95f, 95f); // Slightly smaller for box
	                 logoCell.addElement(img);
	             } catch (Exception e) {
	                 logoCell.addElement(new Paragraph("LOGO", new Font(FontFamily.HELVETICA, 12, Font.BOLD)));
	             }
	         } else {
	             logoCell.addElement(new Paragraph("[LOGO]", new Font(FontFamily.HELVETICA, 10, Font.ITALIC)));
	         }

	         headerTableHeader.addCell(logoCell);

	         // ====== COLUMN 2: HINDI HEADERS BOX ======
	         PdfPCell headerCell1= new PdfPCell();
	         headerCell1.setBorder(PdfPCell.BOX); // Box border
	         headerCell1.setBorderWidth(1f);
	         headerCell1.setBorderColor(BaseColor.BLACK);
	         headerCell1.setPadding(10f);
	         headerCell1.setHorizontalAlignment(Element.ALIGN_CENTER);
	         headerCell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
	         headerCell1.setMinimumHeight(120f); // Same height as logo box

	         BaseFont hindiBaseFont;

	         try (InputStream is = getClass()
	                 .getClassLoader()
	                 .getResourceAsStream("fonts/NotoSansDevanagari-Regular.ttf")) {

	             if (is == null) {
	                 throw new FileNotFoundException("Font not found in classpath");
	             }

	             byte[] fontBytes = IOUtils.toByteArray(is);

	             hindiBaseFont = BaseFont.createFont(
	                     "NotoSansDevanagari-Regular.ttf",
	                     BaseFont.IDENTITY_H,
	                     BaseFont.EMBEDDED,
	                     true,
	                     fontBytes,
	                     null
	             );
	         }

	         Font hindi12 = new Font(hindiBaseFont, 12);
	         Font hindi10 = new Font(hindiBaseFont, 10);
	         Font hindiBold14 = new Font(hindiBaseFont, 14, Font.BOLD);


	        

	         String header1Line1 = rec.optString("header1Line1", "");
	         String header1Line2 = rec.optString("header1Line2", "");
	         String header2Line1 = rec.optString("header2Line1", "");
	         String header2Line2 = rec.optString("header2Line2", "");
	         String header3Line1 = rec.optString("header3Line1", "");
	         String header3Line2 = rec.optString("header3Line2", "");

	         // Create a vertical container for all headers
	         Paragraph headersContainer = new Paragraph();
	         headersContainer.setAlignment(Element.ALIGN_CENTER);

	         // Add headers with spacing
	         if (!header1Line1.isEmpty()) {
	             Paragraph p1 = new Paragraph(header1Line1, hindi12);
	             p1.setAlignment(Element.ALIGN_CENTER);
	             headersContainer.add(p1);
	         }

	         if (!header1Line2.isEmpty()) {
	             Paragraph p2 = new Paragraph(header1Line2, bfBold12);
	             p2.setAlignment(Element.ALIGN_CENTER);
	             headersContainer.add(p2);
	         }

	         if (!header2Line1.isEmpty()) {
	             Paragraph p3 = new Paragraph(header2Line1, hindi12);
	             p3.setAlignment(Element.ALIGN_CENTER);
	             headersContainer.add(p3);
	         }

	         if (!header2Line2.isEmpty()) {
	             Paragraph p4 = new Paragraph(header2Line2, bfBold12);
	             p4.setAlignment(Element.ALIGN_CENTER);
	             headersContainer.add(p4);
	         }

	         if (!header3Line1.isEmpty()) {
	             Paragraph p5 = new Paragraph(header3Line1, hindi12);
	             p5.setAlignment(Element.ALIGN_CENTER);
	             headersContainer.add(p5);
	         }

	         if (!header3Line2.isEmpty()) {
	             Paragraph p6 = new Paragraph(header3Line2, bfBold12);
	             p6.setAlignment(Element.ALIGN_CENTER);
	             headersContainer.add(p6);
	         }

	         headerCell1.addElement(headersContainer);
	         headerTableHeader.addCell(headerCell1);

	         // Add the complete header table to document
	         doc.add(headerTableHeader);
	            
			
				/*
				 * Paragraph p1 = new Paragraph(address1 + " ," + " Ansari Nagar" + " ," + pin);
				 * p1.setAlignment(Element.ALIGN_CENTER); doc.add(p1);
				 * 
				 * doc.add(new Paragraph(" ")); Paragraph countryParagraph; countryParagraph =
				 * new Paragraph("LABORATORY OBSERVATION REPORT", bf14);
				 * countryParagraph.setAlignment(Element.ALIGN_CENTER);
				 * doc.add(countryParagraph);
				 */
               
                
                
				/*
				 * doc.add(new LineSeparator(1.0F, 100.0F, BaseColor.BLACK, 0, (float)
				 * serialVersionUID));
				 */
				/* doc.add(new Paragraph(" ")); */
               

                Paragraph UHID = new Paragraph("UHID: " + regNoPdf, bf10);
                Font subtitleFont = FontFactory.getFont("Times Roman", 9.0F, BaseColor.BLACK);
                Paragraph subTitle = new Paragraph("");
                Paragraph Name = new Paragraph("Name: " + patientNamePdf, bfBold12);
                Paragraph paraWardName = new Paragraph("Ward Name :" + wardName, bf10);
                Paragraph paraUnitName = new Paragraph("Unit Name: " + unit, bf10);
                Paragraph Report_Time = new Paragraph("Report Time:" + reportDate, bf10);
                Paragraph verificationComment = new Paragraph("Age: " + age, bf10);
                Paragraph Sample_Collection = new Paragraph("Sample Collection Date:" + collectionDate, bf10);
                Paragraph peraDeptName = new Paragraph("Department: " + deptName, bf10);
                Paragraph newtable = new Paragraph("Unit In-charge: " + unitInCharge, bf10);
                Paragraph header = new Paragraph("Sample Received Time: " + sampleReceiveTime, bf10);
                Paragraph microbiology = new Paragraph("Reg Date: " + regDate, bf10);
                Paragraph peraPsex = new Paragraph("Sex: " + pSex, bf10);
                Paragraph paraOrderDate = new Paragraph("Date of Requisition: " + requi_date, bf10);
                Paragraph paraSrf_id = new Paragraph("SRF ID: " + srf_id, bf10);
                Paragraph paraOrderByName = new Paragraph("Recommended By: " + order_by_name, bf10);
                Paragraph paraLabName = new Paragraph("Lab Name: " + labName, bf10);
                Paragraph paraLab_reference_no = new Paragraph("Lab Reference NO: " + lab_reference_no, bf10);
                Paragraph paraMrd_no = new Paragraph("MRD NO: " + mrd_no, bf10);;
                
                
                PdfPTable microbiologyhead = new PdfPTable(15);
                microbiologyhead.setWidthPercentage(100.0F);

                // Add cells to the table (similar to legacy code)
                addTableCell(microbiologyhead, UHID, 8, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, subTitle, 1, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, microbiology, 6, 0, Element.ALIGN_LEFT);
                
                addTableCell(microbiologyhead, paraMrd_no, 8, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, subTitle, 1, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, peraDeptName, 6, 0, Element.ALIGN_LEFT);
                
                addTableCell(microbiologyhead, Name, 8, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, subTitle, 1, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, paraWardName, 6, 0, Element.ALIGN_LEFT);
                
                addTableCell(microbiologyhead, peraPsex, 8, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, subTitle, 1, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, verificationComment, 6, 0, Element.ALIGN_LEFT);
                
                addTableCell(microbiologyhead, paraUnitName, 8, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, subTitle, 1, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, newtable, 6, 0, Element.ALIGN_LEFT);
                
                addTableCell(microbiologyhead, paraOrderByName, 8, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, subTitle, 1, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, paraOrderDate, 6, 0, Element.ALIGN_LEFT);
                
                addTableCell(microbiologyhead, Sample_Collection, 8, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, subTitle, 1, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, header, 6, 0, Element.ALIGN_LEFT);
                
                addTableCell(microbiologyhead, paraLabName, 8, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, subTitle, 1, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, paraLab_reference_no, 6, 0, Element.ALIGN_LEFT);
                
                addTableCell(microbiologyhead, Report_Time, 8, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, subTitle, 1, 0, Element.ALIGN_LEFT);
                addTableCell(microbiologyhead, paraSrf_id, 6, 0, Element.ALIGN_LEFT);
                
                doc.add(microbiologyhead);
                doc.add(new Paragraph(" "));
                doc.add(new LineSeparator(1.0F, 100.0F, BaseColor.BLACK, 0, (float) serialVersionUID));
                
                Paragraph z = new Paragraph("Sample Details :" + dailySamplenoStr + " (" + sampleTypeDesc + ") / " +" Report Date:"+ reportDate, bfBold12);
                z.setIndentationLeft(0.0F);
                doc.add(z);
                doc.add(new Paragraph(" "));
                doc.add(new LineSeparator(1.0F, 100.0F, BaseColor.BLACK, 0, (float) serialVersionUID));

                // Add table headers
                PdfPCell rcellCaveat = new PdfPCell(new Phrase("Test Name", bold10));
                rcellCaveat.setColspan(5);
                rcellCaveat.setBorderWidth(2);
                table2.addCell(rcellCaveat);
                
                PdfPCell rcellImportantNote = new PdfPCell(new Phrase("Result", bold10));
                rcellImportantNote.setColspan(3);
                rcellImportantNote.setBorderWidth(2);
                table2.addCell(rcellImportantNote);
                
                PdfPCell ref = new PdfPCell(new Phrase("Reference Range", bold10));
                ref.setColspan(3);
                ref.setBorderWidth(2);
                table2.addCell(ref);
                
                PdfPCell veri = new PdfPCell(new Phrase("Verification Comment", bold10));
                veri.setColspan(3);
                veri.setBorderWidth(2);
                table2.addCell(veri);
                table2.setHeaderRows(1);
                
                //make them global
                PdfPCell obserbDetils;
                
                if (rec.getString("template_used").trim().equalsIgnoreCase("Y") && rec.getLong("template_sl_no") > 0L) {
                	
                	if (rec.getString("is_descriptive_template").trim().equalsIgnoreCase("Y")) {
                        // Handle descriptive template
                        
                        PdfPTable desTempTable = new PdfPTable(1);
                        desTempTable.setWidthPercentage(100.0F);
                        
                        template_caption = rec.getString("template_caption").trim();
                        String subtest_result = rec.getString("sub_test_name");
                        Boolean is_nabl = false;
                        if (is_nabl ) {
                            subtest_result = rec.getString("sub_test_name") + "*";
                        }

                        obserbDetils = new PdfPCell(new Phrase(subtest_result + " (" + rec.getString("template_caption") + ")", 
                            new Font(FontFamily.TIMES_ROMAN, 10.0F, 1)));
                        obserbDetils.setColspan(1);
                        obserbDetils.setBorderWidth(0);
                        obserbDetils.setHorizontalAlignment(Element.ALIGN_CENTER);
                        desTempTable.addCell(obserbDetils);
                        doc.add(desTempTable);
                        
                        String results = rec.getString("descriptive_contents");
                        results = results.replaceAll("&lt;", "<");
                        results = results.replaceAll("&gt;", ">");
                        results = results.replace("</a>", "");
                        String normal_upper_range = "";

                        int beg_inx;
                        int end_inx;
                        String verification_comment = "";
                        for(; results.contains("<a href"); results = results.replace(normal_upper_range, "")) {
                            beg_inx = results.indexOf("<a href");
                            verification_comment = results.substring(beg_inx);
                            end_inx = verification_comment.indexOf(">") + 1;
                            normal_upper_range = verification_comment.substring(0, end_inx);
                        }

                        while(results.contains("<table")) {
                            beg_inx = results.indexOf("<table");
                            verification_comment = results.substring(beg_inx);
                            end_inx = verification_comment.indexOf(">") + 1;
                            normal_upper_range = verification_comment.substring(0, end_inx);
                            results = results.replace(normal_upper_range, "table_tag");
                        }

                        results = results.replace("table_tag", "<table border= '1'  style= 'width: 85%;'>");
                        XMLWorkerHelper worker = XMLWorkerHelper.getInstance();
                        results = results.replace("<td>", "@");
                        results = results.replace("</td>", "$");
                        String[] part = results.split("@");
                        String gt_lt_replacer = "";
                        int open_tag;
                        if (part.length > 1) {
                            results = part[0].toString();

                            for(open_tag = 1; open_tag < part.length; ++open_tag) {
                                gt_lt_replacer = "";
                                if ((part[open_tag].toString().trim().charAt(0) == '>' || part[open_tag].toString().trim().charAt(0) == '<') && 
                                    (part[open_tag].toString().trim().charAt(1) == '.' || isNumeric(part[open_tag].toString().trim().charAt(1) + ""))) {
                                    gt_lt_replacer = "GT " + part[open_tag].toString().trim().substring(1);
                                    part[open_tag] = gt_lt_replacer;
                                }

                                gt_lt_replacer = "";
                                if ((part[open_tag].toString().trim().charAt(part[open_tag].toString().trim().length() - 1) == '>' || 
                                     part[open_tag].toString().trim().charAt(part[open_tag].toString().trim().length() - 1) == '<') && 
                                    (part[open_tag].toString().trim().charAt(part[open_tag].toString().trim().length() - 2) == '.' || 
                                     isNumeric(part[open_tag].toString().trim().charAt(part[open_tag].toString().trim().length() - 2) + ""))) {
                                    gt_lt_replacer = "LT " + part[open_tag].toString().trim().substring(0, part[open_tag].toString().trim().length() - 1);
                                    part[open_tag] = gt_lt_replacer;
                                }

                                results = results + "@" + part[open_tag].toString();
                            }
                        }

                        open_tag = 0;
                        int indx = 0;

                        for(int j = 0; j < results.length(); ++j) {
                            if (results.charAt(j) == '<') {
                                ++open_tag;
                                if (open_tag == 1) {
                                    indx = j;
                                }
                            }

                            if (results.charAt(j) == '>') {
                                --open_tag;
                                if (open_tag == -1) {
                                    indx = j;
                                }
                            }

                            StringBuilder sb;
                            if (open_tag == 2) {
                                sb = new StringBuilder("");
                                sb.append(results.substring(0, indx));
                                sb.append("<b>LessThan</b>");
                                sb.append(results.substring(indx + 1));
                                results = sb.toString();
                                j += 14;
                                --open_tag;
                            }

                            if (open_tag == -1) {
                                sb = new StringBuilder("");
                                sb.append(results.substring(0, indx));
                                sb.append("GreaterThan");
                                sb.append(results.substring(indx + 1));
                                results = sb.toString();
                                j += 17;
                                ++open_tag;
                            }
                        }

                        results = results.replace("@", "<td>");
                        results = results.replace("$", "</td>");
                        worker.parseXHtml(writer, doc, new StringReader(results));
                        
                        desTempTable = new PdfPTable(15);
                        desTempTable.setWidthPercentage(100.0F);
                        
                        PdfPCell verificationCommentNew = new PdfPCell(new Phrase("Verification Comment: ", bold11));
                        verificationCommentNew.setColspan(4);
                        verificationCommentNew.setBorderWidth(0);
                        verificationCommentNew.setHorizontalAlignment(Element.ALIGN_LEFT);
                        desTempTable.addCell(verificationCommentNew);
                        
                        verificationCommentNew = new PdfPCell(new Phrase(rec.getString("verification_comment"), bf10));
                        verificationCommentNew.setColspan(11);
                        verificationCommentNew.setBorderWidth(0);
                        verificationCommentNew.setHorizontalAlignment(Element.ALIGN_LEFT);
                        desTempTable.addCell(verificationCommentNew);
                        doc.add(desTempTable);
                        doc.add(new Paragraph(" "));
                        doc.add(new LineSeparator(1.0F, 100.0F, BaseColor.BLACK, 0, (float) serialVersionUID));
                        
                    }
                	else if (rec.getString("ismicrobiology").trim().equalsIgnoreCase("Y")) {
                		 String test_name = "";
                         String subtest_result = "";
                         String subtest_result_unit = "";
                         String results = "";
                         String normal_upper_range = "";
                         int countColspan = 0;
                         String[][] unitDescriptionMcroBioType2 = new String[][]{
                             {"S", "Sensitive"}, {"HG", "Heavy growth"}, {"I", "Intermediate"}, 
                             {"MG", "Moderate growth"}, {"R", "Resistant"}, {"SG", "Scanty growth"}, 
                             {"RM", "Resistant Mutants"}, {"SBU", "Significant bacteriuria"}
                         };
                         String unitDescriptionMicroBioType2STR = "";
                         String display_col_name_micro_bio_type2 = "";
                         boolean org1Display = false;
                         boolean org2Display = false;
                         boolean org3Display = false;
                         boolean org4Display = false;
                         String display_antibiotics_name_micro_bio_type2 = "";
                         boolean antiBioCheck = false;
                         String templateRemarks = "";
                         
                         templateRemarks = rec.optString("remarks", "").trim();
                         display_col_name_micro_bio_type2 = rec.optString("display_col_name_micro_bio_type2", "").trim();
                         
                         if (!display_col_name_micro_bio_type2.equals("")) {
                             for (String col : display_col_name_micro_bio_type2.split("~")) {
                                 if (col.equalsIgnoreCase("org1")) {
                                     org1Display = true;
                                     ++countColspan;
                                 }
                                 if (col.equalsIgnoreCase("org2")) {
                                     org2Display = true;
                                     ++countColspan;
                                 }
                                 if (col.equalsIgnoreCase("org3")) {
                                     org3Display = true;
                                     ++countColspan;
                                 }
                                 if (col.equalsIgnoreCase("org4")) {
                                     org4Display = true;
                                     ++countColspan;
                                 }
                             }
                         }

                         PdfPTable caption = new PdfPTable(1);
                         caption.setWidthPercentage(100.0F);
                         
                         PdfPTable microTable = new PdfPTable(countColspan + 2);
                         microTable.setWidthPercentage(100.0F);
                         
                         PdfPCell microbiologyCell = new PdfPCell(new Phrase(
                             rec.getString("template_caption"), 
                             new Font(FontFamily.TIMES_ROMAN, 11.0F, 1, BaseColor.RED)
                         ));
                         microbiologyCell.setColspan(1);
                         microbiologyCell.setBorderWidth(0);
                         microbiologyCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                         caption.addCell(microbiologyCell);
                         doc.add(caption);
                         doc.add(new LineSeparator(1.0F, 100.0F, BaseColor.BLACK, 0, (float) serialVersionUID));
                         
                         arrObsSubTemplate = rec.optJSONArray("obsReportTemplateBased");
                         if (arrObsSubTemplate != null && arrObsSubTemplate.length() > 0) {
                             PdfPTable headerTable = new PdfPTable(countColspan + 2);
                             headerTable.setWidthPercentage(100.0F);
                             
                             for (int i = 0; i < arrObsSubTemplate.length(); i++) {
                                 objObsSubTemplate = arrObsSubTemplate.getJSONObject(i);
                                 String antibiotics = objObsSubTemplate.optString("observation_caption", "");
                                 String zoneOfInhibitance1 = objObsSubTemplate.optString("zoneof_inhabitance1", "");
                                 String zoneOfInhibitance2 = objObsSubTemplate.optString("zoneof_inhabitance2", "");
                                 String suspectiblity1 = objObsSubTemplate.optString("suspectiblity_pattern1", "");
                                 String suspectiblity2 = objObsSubTemplate.optString("suspectiblity_pattern2", "");
                                 int header_grp_no = objObsSubTemplate.optInt("header_grp_no", 0);
                                 
                                 display_antibiotics_name_micro_bio_type2 = rec.optString("display_antibiotics_name_micro_bio_type2", "");
                                 
                                 if (!display_antibiotics_name_micro_bio_type2.equals("")) {
                                     antiBioCheck = false;
                                     for (String ab : display_antibiotics_name_micro_bio_type2.split("~")) {
                                         if (ab.equalsIgnoreCase(antibiotics)) {
                                             antiBioCheck = true;
                                         }
                                     }
                                 }

                                 if (i == 0) {
                                     PdfPCell headerCell = new PdfPCell(new Phrase(" Antibiotics ", bold11));
                                     headerCell.setColspan(2);
                                     headerCell.setRowspan(2);
                                     headerCell.setBorderWidth(30);
                                     headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                                     headerTable.addCell(headerCell);
                                     
                                     headerCell = new PdfPCell(new Phrase(" ORGANISM ISOLATED ", bold11));
                                     headerCell.setColspan(countColspan);
                                     headerCell.setBorderWidth(30);
                                     headerCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                                     headerTable.addCell(headerCell);
                                 }

                                 if (header_grp_no == 1) {
                                     if (org1Display) {
                                         addMicroCell(microTable, suspectiblity1, 1, 30, Element.ALIGN_LEFT, bf10);
                                     }
                                     if (org2Display) {
                                         addMicroCell(microTable, suspectiblity2, 1, 30, Element.ALIGN_LEFT, bf10);
                                     }
                                     if (org3Display) {
                                         addMicroCell(microTable, zoneOfInhibitance1, 1, 30, Element.ALIGN_LEFT, bf10);
                                     }
                                     if (org4Display) {
                                         addMicroCell(microTable, zoneOfInhibitance2, 1, 30, Element.ALIGN_LEFT, bf10);
                                     }
                                 } else if (antiBioCheck) {
                                     addMicroCell(microTable, antibiotics, 2, 30, Element.ALIGN_CENTER, bold11);
                                     
                                     if (org1Display) {
                                         addMicroCell(microTable, suspectiblity1, 1, 30, Element.ALIGN_LEFT, bf10);
                                     }
                                     if (org2Display) {
                                         addMicroCell(microTable, suspectiblity2, 1, 30, Element.ALIGN_LEFT, bf10);
                                     }
                                     if (org3Display) {
                                         addMicroCell(microTable, zoneOfInhibitance1, 1, 30, Element.ALIGN_LEFT, bf10);
                                     }
                                     if (org4Display) {
                                         addMicroCell(microTable, zoneOfInhibitance2, 1, 30, Element.ALIGN_LEFT, bf10);
                                     }
                                 }
                             }

                             // Add verification comment
                             addMicroCell(microTable, "Verification Comment :", 2, 30, Element.ALIGN_RIGHT, bold11);
                             addMicroCell(microTable, rec.getString("verification_comment"), countColspan, 30, Element.ALIGN_LEFT, bold11);

                             // Build unit description string
                             for (int i = 0; i < unitDescriptionMcroBioType2.length; i++) {
                                 if (i == 0) {
                                     unitDescriptionMicroBioType2STR = unitDescriptionMcroBioType2[i][0] + ":" + unitDescriptionMcroBioType2[i][1] + " ";
                                 } else {
                                     unitDescriptionMicroBioType2STR += unitDescriptionMcroBioType2[i][0] + ":" + unitDescriptionMcroBioType2[i][1] + " ";
                                 }
                             }

                             PdfPCell descCell = new PdfPCell(new Phrase(
                                 unitDescriptionMicroBioType2STR, 
                                 new Font(FontFamily.TIMES_ROMAN, 9.0F, 0, BaseColor.RED)
                             ));
                             descCell.setColspan(countColspan + 2);
                             descCell.setBorderWidth(30);
                             descCell.setHorizontalAlignment(Element.ALIGN_LEFT);
                             microTable.addCell(descCell);
                             
                             doc.add(headerTable);
                             doc.add(microTable);
                             doc.add(new Paragraph(" "));
                             
                             doc.add(new Paragraph("Key For Gram Stain Findings  ", 
                                 new Font(FontFamily.TIMES_ROMAN, 9.0F, 1, BaseColor.BLACK)));
                             doc.add(new Paragraph("Gpc:gram positive cocci           Gnc:gram negative cocci ", 
                                 new Font(FontFamily.TIMES_ROMAN, 9.0F, 1, BaseColor.BLACK)));
                             doc.add(new Paragraph("Gnb:gram negative bacilli         Gpb:gram positive bacilli  ", 
                                 new Font(FontFamily.TIMES_ROMAN, 9.0F, 1, BaseColor.BLACK)));
                         }

                         doc.add(new Paragraph(" "));
                         doc.add(new LineSeparator(1.0F, 100.0F, BaseColor.BLACK, 0, (float) serialVersionUID));
                	}
                	else {
                        // Regular template handling
                        template_caption = "";
                        arrObsSubTemplate = null;
                        objObsSubTemplate = null;
                        arrNormalRangeIndication = null;
                        objNormalRangeIndication = null;
                        patAgeArr = null;
                        txtnormalRangeStr = "";
                        splitCount = false;
                        tempRange = "";
                        splRemarks = "";
                        genStr = "";
                        
                        template_caption = rec.getString("template_caption").trim();
                        String test_name = rec.getString("sub_test_name");
                        Boolean is_nabl = false;
                        if (is_nabl) {
                            test_name = rec.getString("sub_test_name") + "*";
                        }

						/*
						 * PdfPTable templateHeaderTable = new PdfPTable(15);
						 * templateHeaderTable.setWidthPercentage(100.0F);
						 * 
						 * obserbDetils = new PdfPCell(new Phrase("Test Name", bold10));
						 * obserbDetils.setColspan(6); obserbDetils.setBorderWidth(0);
						 * obserbDetils.setHorizontalAlignment(Element.ALIGN_LEFT);
						 * templateHeaderTable.addCell(obserbDetils);
						 * 
						 * obserbDetils = new PdfPCell(new Phrase("Result", bold10));
						 * obserbDetils.setColspan(3); obserbDetils.setBorderWidth(0);
						 * obserbDetils.setHorizontalAlignment(Element.ALIGN_LEFT);
						 * templateHeaderTable.addCell(obserbDetils);
						 * 
						 * obserbDetils = new PdfPCell(new Phrase("Reference Range", bold10));
						 * obserbDetils.setColspan(3); obserbDetils.setBorderWidth(0);
						 * obserbDetils.setHorizontalAlignment(Element.ALIGN_LEFT);
						 * templateHeaderTable.addCell(obserbDetils);
						 * 
						 * obserbDetils = new PdfPCell(new Phrase("Special Remarks", bold10));
						 * obserbDetils.setColspan(3); obserbDetils.setBorderWidth(0);
						 * obserbDetils.setHorizontalAlignment(Element.ALIGN_LEFT);
						 * templateHeaderTable.addCell(obserbDetils);
						 * 
						 * obserbDetils = new PdfPCell(new Phrase(" ", bold10));
						 * obserbDetils.setColspan(15); obserbDetils.setBorderWidth(0);
						 * obserbDetils.setHorizontalAlignment(Element.ALIGN_LEFT);
						 * templateHeaderTable.addCell(obserbDetils);
						 * 
						 * doc.add(templateHeaderTable);
						 */
                        doc.add(new LineSeparator(1.0F, 100.0F, BaseColor.BLACK, 0, (float) serialVersionUID));
                        
                        PdfPTable templateContentTable = new PdfPTable(15);
                        templateContentTable.setWidthPercentage(100.0F);
                        
                        PdfPCell results = new PdfPCell(new Phrase( template_caption.toUpperCase() , bfBold12));
                        results.setColspan(14);
                        results.setBorderWidth(0);
                        results.setHorizontalAlignment(Element.ALIGN_CENTER);
                        templateContentTable.addCell(results);
                        
                        
                        
                        results = new PdfPCell(new Phrase("", fo11));
                        results.setColspan(3);
                        results.setBorderWidth(0);
                        results.setHorizontalAlignment(Element.ALIGN_CENTER);
                        templateContentTable.addCell(results);
                        
                        
                        
                        arrObsSubTemplate = rec.getJSONArray("obsReportTemplateBased");
                        if (arrObsSubTemplate.length() > 0) {
                            for(int j = 0; j < arrObsSubTemplate.length(); ++j) {
                                objObsSubTemplate = arrObsSubTemplate.getJSONObject(j);
                                if (objObsSubTemplate.getString("is_header_grp_caption").trim().equalsIgnoreCase("Y")) {
                                    results = new PdfPCell(new Phrase(objObsSubTemplate.getString("header_grp_caption"), bold10));
                                    results.setColspan(6);
                                    results.setBorderWidth(0);
                                    results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                    templateContentTable.addCell(results);
                                    
                                    results = new PdfPCell(new Phrase("", fo11));
                                    results.setColspan(3);
                                    results.setBorderWidth(0);
                                    results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                    templateContentTable.addCell(results);
                                    
                                    results = new PdfPCell(new Phrase("", fo11));
                                    results.setColspan(3);
                                    results.setBorderWidth(0);
                                    results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                    templateContentTable.addCell(results);
                                    
                                    results = new PdfPCell(new Phrase("", fo11));
                                    results.setColspan(3);
                                    results.setBorderWidth(0);
                                    results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                    templateContentTable.addCell(results);
                                }

                                arrNormalRangeIndication = objObsSubTemplate.getJSONArray("labNormalRangeIndication");
                                if (arrNormalRangeIndication.length() > 0) {
                                    try {
                                        if (age != null) {
                                            patAgeArr = age.split(" ");
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }

                                    // NOTE: You need to implement ReportCommonMethod or adapt this logic
                                    // For now, I'm creating a simple placeholder
                                    txtnormalRangeStr = this.getObservationNormalRangesForReport(arrNormalRangeIndication, patAgeArr);
                                    String[] sub_parts = txtnormalRangeStr.split("~");
                                    int splitCountInt = Integer.parseInt(sub_parts[0]);
                                    
                                    if (splitCountInt == 0) {
                                        results = new PdfPCell(new Phrase(objObsSubTemplate.getString("observation_caption"), bold11));
                                        results.setColspan(6);
                                        results.setBorderWidth(0);
                                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                        templateContentTable.addCell(results);
                                        
                                        results = new PdfPCell(new Phrase(objObsSubTemplate.getString("observation_result") + " " + 
                                                objObsSubTemplate.getString("unit"), bold11));
                                        results.setColspan(3);
                                        results.setBorderWidth(0);
                                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                        templateContentTable.addCell(results);
                                        
                                        results = new PdfPCell(new Phrase("No Reference Range(s) entry found...", bold11));
                                        results.setColspan(6);
                                        results.setBorderWidth(0);
                                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                        templateContentTable.addCell(results);
                                        
                                        results = new PdfPCell(new Phrase("", bold11));
                                        results.setColspan(15);
                                        results.setBorderWidth(0);
                                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                        templateContentTable.addCell(results);
                                    } else if (splitCountInt == 1) {
                                        tempRange = sub_parts[1];
                                        splRemarks = sub_parts[2];
                                        
                                        results = new PdfPCell(new Phrase(objObsSubTemplate.getString("observation_caption"), bold11));
                                        results.setColspan(6);
                                        results.setBorderWidth(0);
                                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                        templateContentTable.addCell(results);
                                        
                                        results = new PdfPCell(new Phrase(objObsSubTemplate.getString("observation_result") + " " + 
                                                objObsSubTemplate.getString("unit"), bold11));
                                        results.setColspan(3);
                                        results.setBorderWidth(0);
                                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                        templateContentTable.addCell(results);
                                        
                                        results = new PdfPCell(new Phrase(tempRange, bold11));
                                        results.setColspan(3);
                                        results.setBorderWidth(0);
                                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                        templateContentTable.addCell(results);
                                        
                                        results = new PdfPCell(new Phrase(splRemarks, bold11));
                                        results.setColspan(3);
                                        results.setBorderWidth(0);
                                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                        templateContentTable.addCell(results);
                                        
                                        results = new PdfPCell(new Phrase("", bold11));
                                        results.setColspan(15);
                                        results.setBorderWidth(0);
                                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                        templateContentTable.addCell(results);
                                    } else if (splitCountInt == 2) {
                                        tempRange = sub_parts[1];
                                        splRemarks = sub_parts[2];
                                        genStr = sub_parts[3];
                                        
                                        results = new PdfPCell(new Phrase(objObsSubTemplate.getString("observation_caption"), bold11));
                                        results.setColspan(6);
                                        results.setBorderWidth(0);
                                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                        templateContentTable.addCell(results);
                                        
                                        results = new PdfPCell(new Phrase(objObsSubTemplate.getString("observation_result") + " " + 
                                                objObsSubTemplate.getString("unit") + " " + genStr, bold11));
                                        results.setColspan(3);
                                        results.setBorderWidth(0);
                                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                        templateContentTable.addCell(results);
                                        
                                        results = new PdfPCell(new Phrase(tempRange, bold11));
                                        results.setColspan(3);
                                        results.setBorderWidth(0);
                                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                        templateContentTable.addCell(results);
                                        
                                        results = new PdfPCell(new Phrase(splRemarks, bold11));
                                        results.setColspan(3);
                                        results.setBorderWidth(0);
                                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                        templateContentTable.addCell(results);
                                        
                                        results = new PdfPCell(new Phrase("", bold11));
                                        results.setColspan(15);
                                        results.setBorderWidth(0);
                                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                        templateContentTable.addCell(results);
                                    }
                                } else {
                                    results = new PdfPCell(new Phrase(objObsSubTemplate.getString("observation_caption"), bold11));
                                    results.setColspan(6);
                                    results.setBorderWidth(0);
                                    results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                    templateContentTable.addCell(results);
                                    
                                    results = new PdfPCell(new Phrase(objObsSubTemplate.getString("observation_result") + " " + 
                                            objObsSubTemplate.getString("unit"), bold11));
                                    results.setColspan(3);
                                    results.setBorderWidth(0);
                                    results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                    templateContentTable.addCell(results);
                                    
                                    results = new PdfPCell(new Phrase("", bold11));
                                    results.setColspan(3);
                                    results.setBorderWidth(0);
                                    results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                    templateContentTable.addCell(results);
                                    
                                    results = new PdfPCell(new Phrase("", bold11));
                                    results.setColspan(3);
                                    results.setBorderWidth(0);
                                    results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                    templateContentTable.addCell(results);
                                    
                                    results = new PdfPCell(new Phrase("", bold11));
                                    results.setColspan(15);
                                    results.setBorderWidth(0);
                                    results.setHorizontalAlignment(Element.ALIGN_LEFT);
                                    templateContentTable.addCell(results);
                                }
                            }
                        }

                        results = new PdfPCell(new Phrase("Verification Comment: ", bold11));
                        results.setColspan(4);
                        results.setBorderWidth(0);
                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                        templateContentTable.addCell(results);
                        
                        results = new PdfPCell(new Phrase(rec.getString("verification_comment"), bf10));
                        results.setColspan(11);
                        results.setBorderWidth(0);
                        results.setHorizontalAlignment(Element.ALIGN_LEFT);
                        templateContentTable.addCell(results);
                        
                        doc.add(templateContentTable);
                        doc.add(new Paragraph(" "));
                        doc.add(new LineSeparator(1.0F, 100.0F, BaseColor.BLACK, 0, (float) serialVersionUID));
                    }
                	
                }
                else {
                    // Non-template tests handling
                	String test_name = rec.getString("sub_test_name");
                    String subtest_result = rec.getString("subtest_result");
                    String subtest_result_unit = rec.getString("subtest_result_unit");


                    verifyby = rec.getString("verifyby");
                    String results = rec.getString("normal_lower_range");
                    String normal_upper_range = rec.getString("normal_upper_range");
                    String verification_comment = rec.getString("verification_comment");
                    int packTestId = rec.getInt("package_test_id");
                    int packSubTestId = rec.getInt("package_sub_test_id");
                    withOutTemplateExist = true;
                    isExidNormalRange = false;
                    
                    if (results != null && normal_upper_range != null && 
                        (!results.trim().equalsIgnoreCase("0.00") || !normal_upper_range.trim().equalsIgnoreCase("0.00")) && 
                        results.matches("[0-9]+") && normal_upper_range.matches("[0-9]+")) {
                        isExidNormalRange = isExceedNormalRange(
                            new BigDecimal(results.trim()), 
                            new BigDecimal(normal_upper_range.trim()), 
                            subtest_result
                        );
                    }

                    PdfPCell cellPackName;
                    if (prevPkgTestId != packTestId || prevPkgSubTestId != packSubTestId) {
                        if (packTestName != null && packTestName.length() > 0) {
                            cellPackName = new PdfPCell(new Phrase(packTestName, fontColor11));
                            cellPackName.setColspan(14);
                            cellPackName.setBorderWidth(0);
                            table2.addCell(cellPackName);
                        }

                        prevPkgTestId = packTestId;
                        prevPkgSubTestId = packSubTestId;
                    }

                    cellPackName = new PdfPCell(new Phrase(test_name, fo11));
                    cellPackName.setColspan(5);
                    cellPackName.setBorderWidth(0);
                    table2.addCell(cellPackName);
                    
                    PdfPCell rcellImportantNote1;
                    if (isExidNormalRange) {
                        rcellImportantNote1 = new PdfPCell(new Phrase(subtest_result + "   " + subtest_result_unit, bold11));
                    } else {
                        rcellImportantNote1 = new PdfPCell(new Phrase(subtest_result + "   " + subtest_result_unit, fo11));
                    }

                    rcellImportantNote1.setColspan(3);
                    rcellImportantNote1.setBorderWidth(0);
                    table2.addCell(rcellImportantNote1);
                    
                    PdfPCell ref1 = new PdfPCell(new Phrase(results + " - " + normal_upper_range, fo11));
                    ref1.setColspan(3);
                    ref1.setBorderWidth(0);
                    table2.addCell(ref1);
                    
                    PdfPCell veri1 = new PdfPCell(new Phrase(verification_comment + " ", fo11));
                    veri1.setColspan(3);
                    veri1.setBorderWidth(0);
                    table2.addCell(veri1);
                }

                if (withOutTemplateExist) {
                    doc.add(table2);
                }
                
                
                
                
                
                
              
                doc.add(new Paragraph(" "));
                doc.add(new LineSeparator(1.0F, 100.0F, BaseColor.BLACK, 0, (float) serialVersionUID));
                doc.add(new Paragraph(" "));
                doc.add(new Paragraph(" "));
                doc.add(new Paragraph(" "));
                
                Chunk glue = new Chunk(new VerticalPositionMark());
                Paragraph p = new Paragraph("Entered By", bfBold12);
                p.add(new Chunk(glue));
                p.add("Verified By");
                doc.add(p);
                
                if (entryByName != null && entryByName.length() > 1) {
                    entryByName = "(" + entryByName + ")";
                }
                
                Paragraph pp = new Paragraph(entryByName, bfBold12);
                pp.add(new Chunk(glue));
                if (verifiedByName != null && verifiedByName.length() > 1) {
                    verifiedByName = "(" + verifiedByName + ")";
                }
                pp.add(verifiedByName);
                doc.add(pp);
                doc.add(new Paragraph(" "));
                doc.add(new Paragraph(" "));

                // Note: Doctor signature code removed as we don't have Con (Connection) in this version
                // You would need to inject a DataSource or Repository if needed

                doc.add(new Paragraph(" "));
                Paragraph p3;
         

                p3 = new Paragraph("This is an electronically generated report, authorized signature is not required. The test reports have been authenticated. Partial reproduction of the report is not permitted.", bfBold12);
                doc.add(p3);
                doc.close();
                pdf = baos.toByteArray();
			
			
			

		} catch (Exception var153) {
			var153.printStackTrace();
		}

		return pdf;

	}
	
	
	 private void addTableCell(PdfPTable table, Paragraph content, int colspan, int border, int alignment) {
	        PdfPCell cell = new PdfPCell(content);
	        cell.setColspan(colspan);
	        cell.setBorderWidth(border);
	        cell.setHorizontalAlignment(alignment);
	        table.addCell(cell);
	    }

	    

	    private void addMicroCell(PdfPTable table, String content, int colspan, int border, int alignment, Font font) {
	        PdfPCell cell = new PdfPCell(new Phrase(content, font));
	        cell.setColspan(colspan);
	        cell.setBorderWidth(border);
	        cell.setHorizontalAlignment(alignment);
	        table.addCell(cell);
	    }

	    private boolean isExceedNormalRange(BigDecimal lowerRange, BigDecimal upperRange, String result) {
	        try {
	            BigDecimal resultValue = new BigDecimal(result.trim());
	            return resultValue.compareTo(lowerRange) < 0 || resultValue.compareTo(upperRange) > 0;
	        } catch (Exception e) {
	            return false;
	        }
	    }

	    private boolean isNumeric(String str) {
	        try {
	            Double.parseDouble(str);
	            return true;
	        } catch (NumberFormatException e) {
	            return false;
	        }
	    }
	    
	    private String getObservationNormalRangesForReport(JSONArray arrNormalRangeIndication, String[] patAgeArr) {
	        // This is a simplified version. You need to implement the actual logic
	        // from your ReportCommonMethod class
	        try {
	            if (arrNormalRangeIndication.length() > 0) {
	                // Simplified logic - adjust based on your actual requirements
	                JSONObject rangeObj = arrNormalRangeIndication.getJSONObject(0);
	                String lowerRange = rangeObj.optString("lower_range", "");
	                String upperRange = rangeObj.optString("upper_range", "");
	                String remarks = rangeObj.optString("remarks", "");
	                
	                if (lowerRange.isEmpty() && upperRange.isEmpty()) {
	                    return "0~No Reference Range(s) entry found...~";
	                } else {
	                    return "1~" + lowerRange + " - " + upperRange + "~" + remarks + "~";
	                }
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return "0~No Reference Range(s) entry found...~";
	    }

}
