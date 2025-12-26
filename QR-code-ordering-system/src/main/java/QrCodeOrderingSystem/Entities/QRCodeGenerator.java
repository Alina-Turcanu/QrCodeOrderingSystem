package QrCodeOrderingSystem.Entities;

import com.google.zxing.*;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.springframework.stereotype.Component;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Path;


@Component
public class QRCodeGenerator {




    private static final int WIDTH = 300;
    private static final int HEIGHT = 300;

    public void generateQRCode(String text, String filePath) throws WriterException, IOException {
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, WIDTH, HEIGHT);

        Path path = FileSystems.getDefault().getPath(filePath);

        File parentDir = path.toFile().getParentFile();
        if (!parentDir.exists()) {
            parentDir.mkdirs();
        }

        MatrixToImageWriter.writeToPath(bitMatrix, "PNG", path);
    }
}



