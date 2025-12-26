package QrCodeOrderingSystem.Service;


import QrCodeOrderingSystem.Entities.QRCodeGenerator;
import org.springframework.stereotype.Service;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


@Service
public class QrCodeService {

    private static final String QR_CODES_DIR = "qrcodes/"; // unde se salvează fișierele
    private final QRCodeGenerator qrCodeGenerator;


    public QrCodeService(QRCodeGenerator qrCodeGenerator) {
        this.qrCodeGenerator = qrCodeGenerator;
    }


    public String generateAndSaveQrCode(String text, Long menuId) {
        String fileName = "menu_" + menuId + ".png";
        String filePath = QR_CODES_DIR + fileName;

        try {
            qrCodeGenerator.generateQRCode(text, filePath);
            return filePath;
        } catch (Exception e) {
            throw new RuntimeException("Eroare la generarea codului QR", e);
        }
    }

    public Resource loadQrCodeAsResource(String filePath) {
        try {
            Path path = Paths.get(filePath).toAbsolutePath();
            Resource resource = new UrlResource(path.toUri());

            if (!resource.exists() || !resource.isReadable()) {
                throw new RuntimeException("Fișierul QR nu a fost găsit sau nu poate fi citit: " + filePath);
            }

            return resource;

        } catch (Exception e) {
            throw new RuntimeException("Eroare la încărcarea fișierului QR", e);
        }
    }

    public void deleteQrCode(String filePath) {
        try {
            Files.deleteIfExists(Paths.get(filePath));
        } catch (IOException e) {
            throw new RuntimeException("Eroare la ștergerea fișierului QR", e);
        }
    }
}