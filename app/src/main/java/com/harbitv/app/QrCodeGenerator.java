package com.harbitv.app;

import android.graphics.Bitmap;
import android.graphics.Color;
import androidx.annotation.NonNull;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import java.util.EnumMap;
import java.util.Map;

/**
 * Generates a real, scannable QR code with ZXing.
 * (v3.1 drew a decorative matrix that no scanner could decode.)
 */
public final class QrCodeGenerator {

    private QrCodeGenerator() {}

    @NonNull
    public static Bitmap generateQrBitmap(@NonNull String payload, int sizePx) throws WriterException {
        int safeSize = Math.max(220, sizePx);
        Map<EncodeHintType, Object> hints = new EnumMap<>(EncodeHintType.class);
        hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);
        hints.put(EncodeHintType.MARGIN, 2);

        BitMatrix matrix = new QRCodeWriter()
                .encode(payload, BarcodeFormat.QR_CODE, safeSize, safeSize, hints);

        Bitmap bitmap = Bitmap.createBitmap(safeSize, safeSize, Bitmap.Config.ARGB_8888);
        for (int y = 0; y < safeSize; y++) {
            for (int x = 0; x < safeSize; x++) {
                bitmap.setPixel(x, y, matrix.get(x, y) ? Color.BLACK : Color.WHITE);
            }
        }
        return bitmap;
    }
}
