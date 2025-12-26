package QrCodeOrderingSystem.DTO;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDTO {

    private Long restaurantTableId;
    private List<OrderItemRequestDTO> items;


}
