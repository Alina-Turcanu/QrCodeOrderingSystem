package QrCodeOrderingSystem.Service;

import QrCodeOrderingSystem.DTO.RestaurantRequestDTO;
import QrCodeOrderingSystem.DTO.RestaurantResponseDTO;
import QrCodeOrderingSystem.Entities.Restaurant;
import QrCodeOrderingSystem.Repositories.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RestaurantService {

    private RestaurantRepository restaurantRepository;

    @Autowired
    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    @Transactional
    public RestaurantResponseDTO addRestaurant(RestaurantRequestDTO restaurantRequestDTO) {
        Restaurant restaurant = new Restaurant();
        restaurant.setName(restaurantRequestDTO.getName());
        restaurant.setAdress(restaurantRequestDTO.getAdress());
        Restaurant savedRestaurant = restaurantRepository.save(restaurant);
        return mapToRestaurantResponseDTO(savedRestaurant);
    }

    public RestaurantResponseDTO mapToRestaurantResponseDTO(Restaurant restaurant) {
        RestaurantResponseDTO restaurantResponseDTO = new RestaurantResponseDTO();
        restaurantResponseDTO.setId(restaurant.getId());
        restaurantResponseDTO.setName(restaurant.getName());
        restaurantResponseDTO.setAdress(restaurant.getAdress());
        return restaurantResponseDTO;
    }
}
