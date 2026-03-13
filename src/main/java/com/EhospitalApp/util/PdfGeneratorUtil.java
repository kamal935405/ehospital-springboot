package com.EhospitalApp.util;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import java.io.ByteArrayOutputStream;
import com.EhospitalApp.models.MasLabReportConfiguration;


public class PdfGeneratorUtil {
	
	public static byte[] generateLabReportPdf(MasLabReportConfiguration config) throws Exception {
        Document document = new Document(PageSize.A4);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, baos);

        document.open();
        // Example: add headers and logo
        document.add(new Paragraph("Header 1: " + config.getHeader1()));
        document.add(new Paragraph("Header 2: " + config.getHeader2()));
        document.add(new Paragraph("Header 3: " + config.getHeader3()));
        // ... Add more content as needed
        document.add(new Paragraph("Footer: " + config.getLeftFooter()));

        document.close();
        return baos.toByteArray();
    }

}
