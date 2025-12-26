package QrCodeOrderingSystem.DTO;

import lombok.Data;


@Data
public class ProductRequestDTO {

    private String name;
    private Double price;
    private Long categoryId;
}
