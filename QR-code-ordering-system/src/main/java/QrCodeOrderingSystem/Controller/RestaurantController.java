package QrCodeOrderingSystem.Controller;
import QrCodeOrderingSystem.Service.MenuService;
import QrCodeOrderingSystem.Service.OrderService;
import QrCodeOrderingSystem.Service.RestaurantService;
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
}

