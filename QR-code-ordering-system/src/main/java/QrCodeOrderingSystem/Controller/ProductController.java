package QrCodeOrderingSystem.Controller;


import QrCodeOrderingSystem.DTO.ProductRequestDTO;
import QrCodeOrderingSystem.DTO.ProductResponseDTO;
import QrCodeOrderingSystem.Entities.Product;
import QrCodeOrderingSystem.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
    @RequestMapping("/products")
    @RequiredArgsConstructor
    public class ProductController {

        private final ProductService productService;

    @PostMapping("/addProduct")
    public ResponseEntity<ProductResponseDTO>addProduct(@RequestBody ProductRequestDTO productRequestDTO){
        ProductResponseDTO product=productService.addProduct(productRequestDTO);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String>deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
        return   ResponseEntity.ok("Produsul cu id-ul "+id+" a fost sters");
    }
}
