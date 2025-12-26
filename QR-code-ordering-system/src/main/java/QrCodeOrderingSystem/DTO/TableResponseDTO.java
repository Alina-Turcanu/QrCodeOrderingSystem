package QrCodeOrderingSystem.DTO;

import lombok.Data;

@Data
public class TableResponseDTO {

    private Long restaurantId;

    private Integer tableNumber;


    public TableResponseDTO(Long restaurantId, Integer tableNumber) {
        this.restaurantId = restaurantId;
        this.tableNumber = tableNumber;
    }
}
