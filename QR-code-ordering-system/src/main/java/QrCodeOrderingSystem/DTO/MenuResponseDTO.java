package QrCodeOrderingSystem.DTO;

import QrCodeOrderingSystem.Entities.Menu;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MenuResponseDTO {

    private Long id;

    private String name;

    private String qrCodeUrl;

    private String menuUrl;

    private Long restaurantId;

    public static MenuResponseDTO fromEntity(Menu menu) {
        MenuResponseDTO response = new MenuResponseDTO();
        response.setId(menu.getId());
        response.setName(menu.getName());
        response.setMenuUrl("http://localhost:8080/api/menu/" + menu.getId());
        response.setQrCodeUrl("http://localhost:8080/api/menu/" + menu.getId() + "/qr");
        response.setRestaurantId(menu.getRestaurant().getId());
        return response;
    }
}
