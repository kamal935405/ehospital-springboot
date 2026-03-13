package com.EhospitalApp.util;

import net.sourceforge.barbecue.Barcode;
import net.sourceforge.barbecue.BarcodeException;
import net.sourceforge.barbecue.BarcodeFactory;
import net.sourceforge.barbecue.BarcodeImageHandler;
import net.sourceforge.barbecue.env.EnvironmentFactory;
import net.sourceforge.barbecue.output.OutputException;

import org.springframework.stereotype.Component;
import java.io.ByteArrayOutputStream;
import java.io.IOException;



@Component
public class BarcodeGenerator {

	public byte[] generateBarcodeImage(String data) throws BarcodeException, IOException, OutputException {
		return generateBarcodeImage(data, null, null, null, null, null, false, true, false);
	}
	
	/**
	 * Generates a barcode image with specified dimensions and resolution
	 * 
	 * @param data The data to encode in the barcode
	 * @param width The width of the barcode (in pixels)
	 * @param height The height of the barcode (in pixels)
	 * @param resolution The resolution of the barcode (in DPI)
	 * @return byte array of the PNG image
	 * @throws BarcodeException if there's an error generating the barcode
	 * @throws IOException if there's an I/O error
	 * @throws OutputException if there's an output error
	 */
	public byte[] generateBarcodeImage(String data, Integer width, Integer height, Integer resolution) 
	        throws BarcodeException, IOException, OutputException {
	    return generateBarcodeImage(
	        data, 
	        null,   // type (defaults to CODE128)
	        null,   // appid
	        width, 
	        height, 
	        resolution, 
	        false,  // checksum
	        true,   // headless
	        false   // drawText
	    );
	}

	public byte[] generateBarcodeImage(String data, String type, String appid, Integer width, Integer height,
			Integer resolution, boolean checksum, boolean headless, boolean drawText)
			throws BarcodeException, IOException, OutputException {

		// Set headless mode if requested
		if (headless) {
			EnvironmentFactory.setHeadlessMode();
		}

		// Create barcode based on type
		Barcode barcode = createBarcode(type, data, appid, checksum);

		// Configure barcode properties
		barcode.setDrawingText(drawText);
		if (width != null)
			barcode.setBarWidth(width);
		if (height != null)
			barcode.setBarHeight(height);
		if (resolution != null)
			barcode.setResolution(resolution);

		// Generate the barcode image
		try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
			BarcodeImageHandler.writePNG(barcode, out);
			return out.toByteArray();
		}
	}

	private Barcode createBarcode(String type, String data, String appid, boolean checksum)
			throws BarcodeException, IllegalArgumentException {

		if (type == null || type.isEmpty()) {
			return BarcodeFactory.createCode128B(data);
		}

		switch (type.toUpperCase()) {
		case "UCC128":
			if (appid == null) {
				throw new IllegalArgumentException("UCC128 barcode type requires the appid parameter");
			}
			return BarcodeFactory.createUCC128(appid, data);

		case "CODE39":
			return BarcodeFactory.createCode39(data, checksum);

		case "CODE128":
			return BarcodeFactory.createCode128(data);

		case "EAN13":
			return BarcodeFactory.createEAN13(data);

		case "PDF417":
			return BarcodeFactory.createPDF417(data);

		default:
			throw new IllegalArgumentException("Unsupported barcode type: " + type);
		}
	}
}
