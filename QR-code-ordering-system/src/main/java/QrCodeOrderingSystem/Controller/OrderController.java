package QrCodeOrderingSystem.Controller;

import QrCodeOrderingSystem.DTO.OrderRequestDTO;
import QrCodeOrderingSystem.DTO.OrderResponseDTO;
import QrCodeOrderingSystem.Entities.Order;
import QrCodeOrderingSystem.Entities.OrderStatus;
import QrCodeOrderingSystem.Entities.StatusRequest;
import QrCodeOrderingSystem.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;


@RestController
@RequestMapping("/order")
public class OrderController {

    private OrderService orderService;


    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("addOrder/{restaurantId}")
    public ResponseEntity<OrderResponseDTO> addOrder(@PathVariable Long restaurantId, @RequestBody OrderRequestDTO orderRequestDTO) {
        OrderResponseDTO orderResponseDTO = orderService.addOrder(restaurantId, orderRequestDTO);
        return ResponseEntity.ok(orderResponseDTO);
    }


    @GetMapping("/{orderId}/status")
    public ResponseEntity<String> checkOrderStatus(@PathVariable Long orderId) {
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Statusul comenzii cu numarul " + orderId + " este: " + orderService.checkStatus(orderId));
    }
}
