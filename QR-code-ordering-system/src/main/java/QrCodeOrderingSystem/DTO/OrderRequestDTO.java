package QrCodeOrderingSystem.DTO;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDTO {


    private Long userId;

    private Long menuId;

    private List<ProductOrderDTO> products;

}
