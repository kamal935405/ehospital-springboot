package com.EhospitalApp.util;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfTemplate;
import com.itextpdf.text.pdf.PdfWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MyFooter extends PdfPageEventHelper{
	
	   Font ffont;
	   Font ffont10;
	   Font ffont8;
	   PdfTemplate total;
	   SimpleDateFormat simpleDateFormat;
	   String date;

	   public MyFooter() {
	      this.ffont = new Font(FontFamily.TIMES_ROMAN, 12.0F);
	      this.ffont10 = new Font(FontFamily.TIMES_ROMAN, 10.0F);
	      this.ffont8 = new Font(FontFamily.TIMES_ROMAN, 8.0F);
	      this.simpleDateFormat = new SimpleDateFormat("E, dd MMM yyyy hh:mm:ss a");
	      this.date = this.simpleDateFormat.format(new Date());
	   }

	   public void onOpenDocument(PdfWriter writer, Document document) {
	      this.total = writer.getDirectContent().createTemplate(30.0F, 16.0F);
	   }

	   public void onEndPage(PdfWriter writer, Document document) {
	      PdfPTable table = new PdfPTable(3);

	      try {
	         PdfContentByte cb = writer.getDirectContent();
	         Phrase header = new Phrase("Created on : " + this.date, this.ffont8);
	         ColumnText.showTextAligned(cb, 2, header, document.right(), document.top() + 2.0F, 0.0F);
	         table.setWidths(new int[]{24, 24, 2});
	         table.getDefaultCell().setFixedHeight(10.0F);
	         table.getDefaultCell().setBorder(1);
	         new PdfPCell();
	         PdfPCell cell = new PdfPCell();
	         cell.setBorder(0);
	         cell.setHorizontalAlignment(2);
	         cell.setPhrase(new Phrase(String.format("Page %d of", writer.getPageNumber()), this.ffont));
	         table.addCell(cell);
	         Rectangle rect = new Rectangle(577.0F, 825.0F, 18.0F, 15.0F);
	         rect.enableBorderSide(1);
	         rect.enableBorderSide(2);
	         rect.enableBorderSide(4);
	         rect.enableBorderSide(8);
	         rect.setBorderColor(BaseColor.BLACK);
	         rect.setBorderWidth(1.0F);
	         document.add(rect);
	         cell = new PdfPCell(Image.getInstance(this.total));
	         cell.setBorder(0);
	         cell.setBorderWidthTop(1.0F);
	         table.addCell(cell);	      } catch (DocumentException var8) {
	      }

	   }
	

	

}
