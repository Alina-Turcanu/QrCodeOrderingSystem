package QrCodeOrderingSystem.DTO;

import lombok.Data;

import java.util.List;

@Data
public class OrderResponseDTO {


    private Long orderNumber;
    private Integer tableNumber;
    private Long restaurantId;
    private List<OrderItemResponseDTO> items;


    public OrderResponseDTO(Long orderNumber, Integer tableNumber, Long restaurantId, List<OrderItemResponseDTO> items) {
        this.orderNumber = orderNumber;
        this.tableNumber = tableNumber;
        this.restaurantId = restaurantId;
        this.items = items;
    }
}

