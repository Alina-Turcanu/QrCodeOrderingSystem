package QrCodeOrderingSystem.DTO;

import QrCodeOrderingSystem.Entities.Category;
import lombok.Data;

@Data
public class ProductRequestDTO {


    private String name;

   // private Long menuId;

    private Long categoryId;

    private double price;
}
