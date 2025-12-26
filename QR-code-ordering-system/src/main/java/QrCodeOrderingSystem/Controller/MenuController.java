package QrCodeOrderingSystem.Controller;


import QrCodeOrderingSystem.DTO.*;
import QrCodeOrderingSystem.Entities.Menu;
import QrCodeOrderingSystem.Service.CategoryService;
import QrCodeOrderingSystem.Service.MenuService;
import QrCodeOrderingSystem.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.core.io.Resource;

@RestController
@RequestMapping("/menu")


public class MenuController {


    private MenuService menuService;
    private CategoryService categoryService;
    private ProductService productService;


    @Autowired
    public MenuController(MenuService menuService, CategoryService categoryService, ProductService productService) {
        this.menuService = menuService;
        this.categoryService = categoryService;
        this.productService = productService;
    }



    @GetMapping("/{id}")
    public ResponseEntity<MenuResponseDTO> getMenu(@PathVariable Long id) {
        return ResponseEntity.ok(menuService.getMenu(id));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMenu(@PathVariable Long id) {
        menuService.deleteMenu(id);
        return ResponseEntity.ok("Meniul cu id-ul " + id + " a fost sters");
    }

    @GetMapping("/{id}/getQr")
    public ResponseEntity<Resource> getMenuQrCode(@PathVariable Long id) {
        Resource qr = menuService.getMenuQrCode(id);
        return ResponseEntity.ok(qr);
    }

    @PostMapping("/{menuId}/addCategory")
    public ResponseEntity<CategoryResponseDTO> addCategory(@PathVariable Long menuId, @RequestBody CategoryRequestDTO categoryRequestDTO) {
        CategoryResponseDTO category = categoryService.addCategory(menuId, categoryRequestDTO);
        return ResponseEntity.ok(category);
    }


    @DeleteMapping("/deleteCategory/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.ok("Categoria cu id-ul " + id + " a fost stearsa");
    }


}


