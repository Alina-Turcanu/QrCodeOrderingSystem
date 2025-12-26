package QrCodeOrderingSystem.Entities;



import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Data
@Table(name = "admin_users")
    public class AdminUser {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(unique = true)
        private String email;

        private String password;

        @Enumerated(EnumType.STRING)
        private Role role; // ADMIN
    }
