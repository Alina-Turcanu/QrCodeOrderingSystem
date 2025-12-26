package QrCodeOrderingSystem.Controller;

import QrCodeOrderingSystem.DTO.AuthRequest;
import QrCodeOrderingSystem.DTO.AuthResponse;
import QrCodeOrderingSystem.Entities.AdminUser;
import QrCodeOrderingSystem.Repositories.AdminUserRepository;
import QrCodeOrderingSystem.Service.JwtTokenService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AdminUserRepository adminRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;

    public AuthController(AdminUserRepository adminRepo,
                          PasswordEncoder passwordEncoder,
                          JwtTokenService jwtTokenService) {
        this.adminRepo = adminRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenService = jwtTokenService;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {

        AdminUser admin = adminRepo.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(request.password(), admin.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtTokenService.generateToken(
                admin.getEmail(),
                admin.getRole().name()
        );

        return new AuthResponse(token);
    }
}
