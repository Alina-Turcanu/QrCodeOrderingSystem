package QrCodeOrderingSystem.Service;
import QrCodeOrderingSystem.DTO.*;
import QrCodeOrderingSystem.Entities.*;
import QrCodeOrderingSystem.Repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private RestaurantRepository restaurantRepository;
    private MenuRepository menuRepository;
    private OrderRepository orderRepository;
    private RestaurantTableRepository restaurantTableRepository;
    private ProductRepository productRepository;


    @Autowired
    public OrderService(RestaurantTableRepository restaurantTableRepository, RestaurantRepository restaurantRepository, MenuRepository menuRepository, OrderRepository orderRepository, ProductRepository productRepository) {
        this.restaurantTableRepository = restaurantTableRepository;
        this.restaurantRepository = restaurantRepository;
        this.menuRepository = menuRepository;
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }


    @Transactional
    public OrderResponseDTO createOrder(OrderRequestDTO request) {
        RestaurantTable restaurantTable = restaurantTableRepository.findById(request.getRestaurantTableId()).orElseThrow(() -> new RuntimeException("table not found"));
        Order order = new Order();
        order.setTable(restaurantTable);
        order.setCreatedAt(LocalDateTime.now());
        order.setOrderNumber(System.currentTimeMillis());
        order.setRestaurant(restaurantTable.getRestaurant());
        order.setStatus(OrderStatus.NEW);
        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderItemRequestDTO itemDTO : request.getItems()) {

            Product product = productRepository
                    .findById(itemDTO.getProductId())
                    .orElseThrow(() -> new RuntimeException("Invalid product"));

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(itemDTO.getQuantity());

            orderItems.add(item);
        }

        order.setItems(orderItems);

        orderRepository.save(order);

        return mapToResponse(order);
    }


    private OrderResponseDTO mapToResponse(Order order) {

        List<OrderItemResponseDTO> items = order.getItems().stream()
                .map(item -> {
                    OrderItemResponseDTO dto = new OrderItemResponseDTO();
//                    dto.setProductId(item.getId());
                    dto.setProductId(item.getProduct().getId());
                    dto.setQuantity(item.getQuantity());
                    return dto;
                })
                .toList();

        return new OrderResponseDTO(
                order.getOrderNumber(),
                order.getTable().getTableNumber(),
                order.getRestaurant().getId(),
                items);
    }

    @Transactional
    public void cancelOrder(Long orderId) {
        orderRepository.deleteById(orderId);
    }


    public String payOrder(Long orderId, PaymentMethod method) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Comanda nu a fost gasita"));
        if (method == PaymentMethod.CASH || method == PaymentMethod.CARD) {
            order.setPaid(true);
            order.setStatus(OrderStatus.PAID);
            orderRepository.save(order);
            return "Plata a fost efectuata cu succes prin " + method;
        }
        if (method == PaymentMethod.CASH) {
            order.setPaid(true);
            order.setStatus(OrderStatus.PAID);
            orderRepository.save(order);

            return "Plata cash a fost inregistrata cu succes";
        }
        if (method == PaymentMethod.CARD) {
            boolean paymentSuccess = processCardPayment(order);

            if (paymentSuccess) {
                order.setPaid(true);
                order.setStatus(OrderStatus.PAID);
                orderRepository.save(order);
                return "Plata cu cardul a fost efectuata cu succes";
            } else {
                return "Plata cu cardul a esuat";
            }
        }
            return "Plata nu a reusit";
    }
    private boolean processCardPayment(Order order) {
        return true;
    }


}


