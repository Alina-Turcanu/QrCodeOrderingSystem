package QrCodeOrderingSystem.Config;

import QrCodeOrderingSystem.Entities.AdminUser;
import QrCodeOrderingSystem.Entities.Role;
import QrCodeOrderingSystem.Repositories.AdminUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminInitializer implements CommandLineRunner {

    private final AdminUserRepository repo;
    private final PasswordEncoder encoder;

    public AdminInitializer(AdminUserRepository repo,
                            PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {

        if (repo.findByEmail("admin@local").isEmpty()) {
            AdminUser admin = new AdminUser();
            admin.setEmail("admin@local");
            admin.setPassword(encoder.encode("admin123"));
            admin.setRole(Role.ADMIN);
            repo.save(admin);
        }
    }
}
