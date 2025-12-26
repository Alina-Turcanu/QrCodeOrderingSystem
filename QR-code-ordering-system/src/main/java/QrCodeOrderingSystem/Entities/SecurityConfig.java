package QrCodeOrderingSystem.Entities;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;


@Configuration
@EnableMethodSecurity
public class SecurityConfig {

        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
            http
                    .csrf(csrf -> csrf.disable())
                    .authorizeHttpRequests(auth -> auth
                            // 1. Rute publice pentru clienți
                            .requestMatchers("/api/public/**").permitAll()

                            // 2. Rute securizate pentru angajați
                            .requestMatchers("/api/admin/**").hasAnyRole("ADMIN", "STAFF")

                            .anyRequest().authenticated()
                    )
                    .httpBasic(withDefaults()); // de început, ușor. Poți face JWT mai târziu.

            return http.build();
        }

        @Bean
        public UserDetailsService userDetailsService() {
            UserDetails admin = User.withUsername("admin")
                    .password(passwordEncoder().encode("admin123"))
                    .roles("ADMIN")
                    .build();

            UserDetails staff = User.withUsername("staff")
                    .password(passwordEncoder().encode("staff123"))
                    .roles("STAFF")
                    .build();

            return new InMemoryUserDetailsManager(admin, staff);
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
            return new BCryptPasswordEncoder();
        }
    }
