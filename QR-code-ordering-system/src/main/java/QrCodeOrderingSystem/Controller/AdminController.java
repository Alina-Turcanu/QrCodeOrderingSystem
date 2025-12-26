package QrCodeOrderingSystem.Controller;

import QrCodeOrderingSystem.Entities.OrderStatus;
import QrCodeOrderingSystem.Entities.StatusRequest;
import QrCodeOrderingSystem.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;


@RestController
@RequestMapping("/admin")
public class AdminController {

    private OrderService orderService;


    @Autowired
    public AdminController(OrderService orderService) {
        this.orderService = orderService;
    }


    @PatchMapping("/{orderId}/changeStatus")
    public ResponseEntity<String> changeStatus(@PathVariable Long orderId, @RequestBody StatusRequest request) {
        OrderStatus newStatus;

        try {
            newStatus = OrderStatus.valueOf(request.getStatus().toUpperCase());
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest()
                    .body("Invalid status: " + request.getStatus() +
                            ". Allowed: " + Arrays.toString(OrderStatus.values()));
        }

        String changed = orderService.changeStatus(orderId, newStatus);
        return ResponseEntity.ok("Status changed to: " + changed);
    }

    //        String newStatus = orderService.changeStatus(orderId, request.getStatus());
//        return ResponseEntity.ok("Status changed to:" + newStatus);


}
