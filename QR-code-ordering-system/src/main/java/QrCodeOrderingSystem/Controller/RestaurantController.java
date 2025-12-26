package QrCodeOrderingSystem.Controller;

import QrCodeOrderingSystem.DTO.*;
import QrCodeOrderingSystem.Entities.Menu;
import QrCodeOrderingSystem.Repositories.RestaurantRepository;
import QrCodeOrderingSystem.Service.MenuService;
import QrCodeOrderingSystem.Service.OrderService;
import QrCodeOrderingSystem.Service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController {

    private RestaurantService restaurantService;
    private OrderService orderService;
    private MenuService menuService;


    public RestaurantController(RestaurantService restaurantService, OrderService orderService, MenuService menuService) {
        this.restaurantService = restaurantService;
        this.orderService = orderService;
        this.menuService = menuService;
    }

    @PostMapping("/add")
    public ResponseEntity<RestaurantResponseDTO> addRestaurant(@RequestBody RestaurantRequestDTO restaurantRequestDTO) {
        RestaurantResponseDTO restaurantResponseDTO = restaurantService.addRestaurant(restaurantRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(restaurantResponseDTO);
    }

    @PostMapping("{restaurantId}/addMenu")
    public ResponseEntity<MenuResponseDTO> add(@PathVariable Long restaurantId, @RequestBody MenuRequestDTO menuRequestDTO) {
        MenuResponseDTO menu = menuService.addMenu(restaurantId, menuRequestDTO);
        return ResponseEntity.ok(menu);
    }

}
