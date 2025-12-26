package QrCodeOrderingSystem.DTO;

import lombok.Data;

@Data
public class ProductResponseDTO {

    private Long id;

    private String name;

    private Long categoryId;

    private double price;

}
