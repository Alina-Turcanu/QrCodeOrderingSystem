package QrCodeOrderingSystem.Controller;

import QrCodeOrderingSystem.DTO.*;
import QrCodeOrderingSystem.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private MenuService menuService;
    private CategoryService categoryService;
    private ProductService productService;
    private RestaurantTableService restaurantTableService;
    private RestaurantService restaurantService;

    @Autowired
    public AdminController(MenuService menuService, CategoryService categoryService, ProductService productService, RestaurantTableService restaurantTableService, RestaurantService restaurantService) {
        this.menuService = menuService;
        this.categoryService = categoryService;
        this.productService = productService;
        this.restaurantTableService = restaurantTableService;
        this.restaurantService = restaurantService;
    }

    @PostMapping("/addRestaurant")
    public ResponseEntity<RestaurantResponseDTO>addRestaurant(@RequestBody RestaurantRequestDTO restaurantRequestDTO){
       return ResponseEntity.ok(restaurantService.addRestaurant(restaurantRequestDTO));
    }

    @PostMapping("/createMenu")
    public MenuResponseDTO createMenu(@RequestBody MenuRequestDTO request) {
        return menuService.addMenu(request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMenu(@PathVariable Long id) {
        menuService.deleteMenu(id);
        return ResponseEntity.ok("Meniul cu id-ul " + id + " a fost sters");
    }


    @PostMapping("/newCategory/{meniuId}")
    public CategoryResponseDTO createCategory(@RequestBody CategoryRequestDTO request, @PathVariable Long meniuId) {
        return categoryService.addCategory(meniuId, request);
    }

    @DeleteMapping("/deleteCategory/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.ok("Categoria cu id-ul " + id + " a fost stearsa");
    }

    @PostMapping("/product")
    public ProductResponseDTO createProduct(@RequestBody ProductRequestDTO request) {
        return productService.addProduct(request);
    }

    @PostMapping("/newTable/{restaurantId}")
    public ResponseEntity<TableResponseDTO > createTable(@PathVariable Long restaurantId,@RequestBody TableRequestDTO tableNumber) {
        return ResponseEntity.ok(restaurantTableService.createTable(restaurantId,tableNumber));
    }


}
