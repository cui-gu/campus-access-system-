package com.user.Util;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

public class QRCodeUtil {
    private static final int WIDTH = 300;
    private static final int HEIGHT = 300;
    private static final String CHARSET = "UTF-8";
    private static final String FORMAT = "png";

    public static String generateQRCodeBase64(String content) {
        try {
            Map<EncodeHintType, Object> hints = new HashMap<>();
            hints.put(EncodeHintType.CHARACTER_SET, CHARSET);
            BitMatrix bitMatrix = new MultiFormatWriter().encode(content, BarcodeFormat.QR_CODE, WIDTH, HEIGHT, hints);

            BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
            for (int x = 0; x < WIDTH; x++) {
                for (int y = 0; y < HEIGHT; y++) {
                    image.setRGB(x, y, bitMatrix.get(x, y) ? 0xFF000000 : 0xFFFFFFFF);
                }
            }

            try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
                ImageIO.write(image, FORMAT, os);
                return "data:image/" + FORMAT + ";base64," + Base64.encode(os.toByteArray());
            }
        } catch (WriterException | java.io.IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    // Base64编码工具（需自行实现或引入Commons Codec库）
    private static class Base64 {
        public static String encode(byte[] bytes) {
            return java.util.Base64.getEncoder().encodeToString(bytes);
        }
    }
}