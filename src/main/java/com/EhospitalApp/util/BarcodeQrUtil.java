package com.EhospitalApp.util;

import com.google.zxing.*;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import javax.imageio.ImageIO;

import org.springframework.stereotype.Component;

@Component
public class BarcodeQrUtil {

    public static String toBase64Png(BitMatrix matrix, String format) throws Exception {
        BufferedImage img = MatrixToImageWriter.toBufferedImage(matrix);
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            ImageIO.write(img, format, baos);
            return Base64.getEncoder().encodeToString(baos.toByteArray());
        }
    }

    public static String generateBarcodeBase64(String text, int width, int height) throws Exception {
        Map<EncodeHintType, Object> hints = new HashMap<>();
        hints.put(EncodeHintType.MARGIN, 1);
        BitMatrix bm = new MultiFormatWriter().encode(text, BarcodeFormat.CODE_128, width, height, hints);
        return toBase64Png(bm, "png");
    }

    public static String generateQrBase64(String text, int size) throws Exception {
        Map<EncodeHintType, Object> hints = new HashMap<>();
        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);
        hints.put(EncodeHintType.MARGIN, 1);
        BitMatrix bm = new MultiFormatWriter().encode(text, BarcodeFormat.QR_CODE, size, size, hints);
        return toBase64Png(bm, "png");
    }
}

