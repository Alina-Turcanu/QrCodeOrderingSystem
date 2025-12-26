package QrCodeOrderingSystem.Controller;


import QrCodeOrderingSystem.DTO.*;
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



    @GetMapping("/{id}/getQr")
    public ResponseEntity<Resource> getMenuQrCode(@PathVariable Long id) {
        Resource qr = menuService.getMenuQrCode(id);
        return ResponseEntity.ok(qr);
    }
}


