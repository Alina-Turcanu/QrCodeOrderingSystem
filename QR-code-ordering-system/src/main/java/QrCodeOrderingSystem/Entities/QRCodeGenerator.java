package QrCodeOrderingSystem.Entities;

import com.google.zxing.*;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


@Component
public class QRCodeGenerator {


//    public String generateQRCode(String text, String filePath) throws WriterException, IOException {
//        QRCodeWriter qrCodeWriter = new QRCodeWriter();
//        BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, 300, 300);
//
//        Path path = FileSystems.getDefault().getPath(filePath);
//        Files.createDirectories(path.getParent());
//        MatrixToImageWriter.writeToPath(bitMatrix, "PNG", path);
//
//        return filePath;
//    }


    private static final int WIDTH = 300;
    private static final int HEIGHT = 300;

    /**
     * Generează un fișier QR code PNG pentru textul dat și îl salvează la path-ul specificat
     */
    public void generateQRCode(String text, String filePath) throws WriterException, IOException {
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, WIDTH, HEIGHT);

        Path path = FileSystems.getDefault().getPath(filePath);

        // Crează folderul dacă nu există
        File parentDir = path.toFile().getParentFile();
        if (!parentDir.exists()) {
            parentDir.mkdirs();
        }

        MatrixToImageWriter.writeToPath(bitMatrix, "PNG", path);
    }
}



