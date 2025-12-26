package QrCodeOrderingSystem.Entities;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class RestaurantTable {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name="restaurant_id")
    private Restaurant restaurant;

    @Column(unique = true, nullable = false)
    private Integer tableNumber;
}


