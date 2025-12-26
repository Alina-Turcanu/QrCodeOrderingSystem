package QrCodeOrderingSystem.Repositories;

import QrCodeOrderingSystem.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
