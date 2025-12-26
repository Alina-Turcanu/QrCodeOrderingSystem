package QrCodeOrderingSystem.Service;

import QrCodeOrderingSystem.DTO.ProductRequestDTO;
import QrCodeOrderingSystem.DTO.ProductResponseDTO;
import QrCodeOrderingSystem.Entities.Category;
import QrCodeOrderingSystem.Entities.Menu;
import QrCodeOrderingSystem.Entities.Product;
import QrCodeOrderingSystem.Entities.Restaurant;
import QrCodeOrderingSystem.Repositories.CategoryRepository;
import QrCodeOrderingSystem.Repositories.MenuRepository;
import QrCodeOrderingSystem.Repositories.ProductRepository;
import QrCodeOrderingSystem.Repositories.RestaurantRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private ProductRepository productRepository;

    private RestaurantRepository restaurantRepository;

    private CategoryRepository categoryRepository;

    private MenuRepository menuRepository;

    @Autowired
    public ProductService(ProductRepository productRepository, RestaurantRepository restaurantRepository, CategoryRepository categoryRepository, MenuRepository menuRepository) {
        this.productRepository = productRepository;
        this.restaurantRepository = restaurantRepository;
        this.categoryRepository = categoryRepository;
        this.menuRepository = menuRepository;
    }

    @Transactional
    public ProductResponseDTO addProduct(ProductRequestDTO productRequestDTO) {
        Product product = new Product();
        //Menu menu = menuRepository.findById(productRequestDTO.getMenuId()).orElseThrow(() -> new RuntimeException("Menu not found"));
        Category category = categoryRepository.findById(productRequestDTO.getCategoryId()).orElseThrow(() -> new RuntimeException("Menu not found"));
        product.setName(productRequestDTO.getName());
        //product.setMenu(menu);
        product.setCategory(category);
        product.setPrice(productRequestDTO.getPrice());
        Product savedProduct = productRepository.save(product);
        return mapToResponseDTO(savedProduct);
    }

    public ProductResponseDTO mapToResponseDTO(Product product) {
        ProductResponseDTO productResponseDTO = new ProductResponseDTO();
        productResponseDTO.setId(product.getId());
        productResponseDTO.setName(product.getName());
       // productResponseDTO.setMenuId(product.getMenu().getId());
        productResponseDTO.setCategoryId(product.getCategory().getId());
        productResponseDTO.setPrice(product.getPrice());
        return productResponseDTO;
    }


    public void deleteProduct(long id){
        productRepository.deleteById(id);
    }

    public List<Product> getAllProducts(Long restaurantId) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId).orElseThrow(() -> new RuntimeException("Restaurantul nu a fost gasit"));
        return restaurant.getMenus().stream()
                .flatMap(menu -> menu.getCategories().stream())
                .flatMap(category -> category.getProducts().stream())
                .collect(Collectors.toList());
    }
}

