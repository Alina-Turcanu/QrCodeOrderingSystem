package QrCodeOrderingSystem.Controller;

import QrCodeOrderingSystem.DTO.OrderRequestDTO;
import QrCodeOrderingSystem.DTO.OrderResponseDTO;
import QrCodeOrderingSystem.DTO.UserRequestDTO;
import QrCodeOrderingSystem.DTO.UserResponseDTO;
import QrCodeOrderingSystem.Entities.User;
import QrCodeOrderingSystem.Service.OrderService;
import QrCodeOrderingSystem.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/addUser")
    public ResponseEntity<UserResponseDTO> addUser(@RequestBody UserRequestDTO userRequestDTO) {
        UserResponseDTO userResponseDTO = userService.addUser(userRequestDTO);
        return ResponseEntity.ok(userResponseDTO);
    }
}
