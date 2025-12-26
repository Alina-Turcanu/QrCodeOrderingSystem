package QrCodeOrderingSystem.Service;


import QrCodeOrderingSystem.DTO.OrderRequestDTO;
import QrCodeOrderingSystem.DTO.OrderResponseDTO;
import QrCodeOrderingSystem.DTO.ProductOrderDTO;
import QrCodeOrderingSystem.DTO.ProductResponseDTO;
import QrCodeOrderingSystem.Entities.*;
import QrCodeOrderingSystem.Repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final RestaurantRepository restaurantRepository;
    private final MenuRepository menuRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;


    @Autowired
    public OrderService(RestaurantRepository restaurantRepository, MenuRepository menuRepository, UserRepository userRepository, OrderRepository orderRepository) {
        this.restaurantRepository = restaurantRepository;
        this.menuRepository = menuRepository;
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public OrderResponseDTO addOrder(Long restaurantId, OrderRequestDTO orderRequestDTO) {
        // 1️⃣ Găsește restaurantul și meniul
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
//
        Menu menu = menuRepository.findById(orderRequestDTO.getMenuId())
                .orElseThrow(() -> new RuntimeException("Menu not found"));

        if (!menu.getRestaurant().getId().equals(restaurant.getId())) {
            throw new RuntimeException("This menu does not belong to the given restaurant");
        }

        //  2️⃣ Colectează toate produsele disponibile din meniuri
        List<Product> availableProducts = menu.getCategories().stream()
                .flatMap(category -> category.getProducts().stream())
                .toList();

        User user = userRepository.findById(orderRequestDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = new Order();
        order.setRestaurant(restaurant);
        order.setClient(user);
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.placed);

        // 3️⃣ Creează orderItems și extrage numele produselor într-un singur pas
        List<OrderItem> orderItems = orderRequestDTO.getProducts().stream()
                .map(productOrder -> {
                    Product product = availableProducts.stream()
                            .filter(p -> p.getName().equalsIgnoreCase(productOrder.getName()))
                            .findFirst()
                            .orElseThrow(() -> new RuntimeException(
                                    "Product not found in this menu: " + productOrder.getName()));

                    OrderItem item = new OrderItem();
                    item.setProduct(product);
                    item.setOrder(order);
                    item.setQuantity(productOrder.getQuantity());
                    return item;
                })
                .toList();

        order.setItems(orderItems);
        orderRepository.save(order);

        // 4️⃣ Creează DTO-ul de răspuns cu numele produselor sortate alfabetic
        OrderResponseDTO orderResponseDTO = new OrderResponseDTO();
        orderResponseDTO.setUserId(orderRequestDTO.getUserId());
        orderResponseDTO.setMenuId(orderRequestDTO.getMenuId());

        orderResponseDTO.setProducts(
                orderItems.stream()
                        .map(item -> item.getProduct().getName())
                        .sorted()
                        .toList()
        );

        return orderResponseDTO;
    }

    @Transactional
    public String changeStatus(Long orderId, OrderStatus orderStatus) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(orderStatus);
        return order.getStatus().name();
    }

    @Transactional
    public String checkStatus(Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order with number " + orderId + " not found"));
        return order.getStatus().toString();
    }


}
