package QrCodeOrderingSystem.DTO;
import lombok.Data;
import QrCodeOrderingSystem.Entities.PaymentMethod;

@Data
public class ChoosePaymentRequest {
    private PaymentMethod method; // CASH / CARD
}
