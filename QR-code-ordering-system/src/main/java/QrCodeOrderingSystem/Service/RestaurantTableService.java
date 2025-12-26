package QrCodeOrderingSystem.Service;

import QrCodeOrderingSystem.DTO.TableRequestDTO;
import QrCodeOrderingSystem.DTO.TableResponseDTO;
import QrCodeOrderingSystem.Entities.Restaurant;
import QrCodeOrderingSystem.Entities.RestaurantTable;
import QrCodeOrderingSystem.Repositories.RestaurantRepository;
import QrCodeOrderingSystem.Repositories.RestaurantTableRepository;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RestaurantTableService {


    private RestaurantRepository restaurantRepository;
    private RestaurantTableRepository restaurantTableRepository;


    @Autowired
    public RestaurantTableService(RestaurantRepository restaurantRepository, RestaurantTableRepository restaurantTableRepository) {
        this.restaurantRepository = restaurantRepository;
        this.restaurantTableRepository = restaurantTableRepository;
    }

    @Transactional
    public TableResponseDTO createTable(Long restaurantId, TableRequestDTO tableNumber) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId).orElseThrow(() -> new RuntimeException("Restaurant not found"));
        if (restaurantTableRepository.existsByTableNumber(tableNumber.tableNumber())) {
            throw new RuntimeException("Table already exists");
        }

        RestaurantTable table = new RestaurantTable();
        table.setTableNumber(tableNumber.tableNumber());
        table.setRestaurant(restaurant);

        RestaurantTable restaurantTable= restaurantTableRepository.save(table);
        return new TableResponseDTO(restaurantId,tableNumber.tableNumber());
    }
}
