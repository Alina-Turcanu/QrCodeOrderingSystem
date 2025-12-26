package QrCodeOrderingSystem.Entities;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;


   // private Menu menu;

    private Double price;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

}

