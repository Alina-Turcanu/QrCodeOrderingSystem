package QrCodeOrderingSystem.DTO;

import lombok.Data;

import java.util.List;

@Data
public class OrderResponseDTO {
    private Long userId;

    private Long menuId;

    private List<String> products;

}
