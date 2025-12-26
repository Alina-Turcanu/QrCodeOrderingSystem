package QrCodeOrderingSystem.Controller;

import QrCodeOrderingSystem.DTO.OrderRequestDTO;
import QrCodeOrderingSystem.DTO.OrderResponseDTO;
import QrCodeOrderingSystem.Entities.PaymentMethod;
import QrCodeOrderingSystem.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;


@RestController
@RequestMapping("/orders")
public class OrderController {

    private OrderService orderService;


    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/addOrder")
    public ResponseEntity<OrderResponseDTO> addOrder(@RequestBody OrderRequestDTO orderRequestDTO) {
        OrderResponseDTO orderResponseDTO = orderService.createOrder(orderRequestDTO);
        return ResponseEntity.ok(orderResponseDTO);
    }

    @DeleteMapping("/cancelOrder/{orderId}")
    public ResponseEntity<String>cancelOrder(@PathVariable Long orderId){
        orderService.cancelOrder(orderId);
        return ResponseEntity.ok("Comanda cu numarul "+ orderId + " a fost anulata");
    }

    @PostMapping("/payOrder/{orderId}")
    public ResponseEntity<String>payOrder(@PathVariable Long orderId, @RequestParam PaymentMethod paymentMethod){
        return ResponseEntity.ok(orderService.payOrder(orderId,paymentMethod));

    }
}
