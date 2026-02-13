package fad.foodanddrink.controller;

import fad.foodanddrink.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
@CrossOrigin("*")
public class ProductController {

    @Autowired
    private fad.foodanddrink.services.ProductService productService;

    // ၁။ CREATE (Add Product with Multiple Images)
    @PostMapping(value = "/add_product", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Product> createProduct(
            @RequestPart("product") String productJson,
            @RequestPart("images") MultipartFile[] imageFiles) throws IOException {
        return ResponseEntity.ok(productService.saveProduct(productJson, imageFiles));
    }

    // ၂။ READ ALL
    @GetMapping("/all_product")
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProduct());
    }

    // ၃။ READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    // ၄။ UPDATE (Replace product info and images)
    @PutMapping(value = "/update/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Product> updateProduct(
            @PathVariable int id,
            @RequestPart("product") String productJson,
            @RequestPart(value = "images", required = false) MultipartFile[] imageFiles) throws IOException {
        return ResponseEntity.ok(productService.updateProduct(id, productJson, imageFiles));
    }

    // ၅။ DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully");
    }

    @GetMapping("/today-special")
    public ResponseEntity<List<Product>> getTodaySpecial() {
        String today = LocalDate.now()
                .getDayOfWeek()
                .getDisplayName(TextStyle.FULL, Locale.ENGLISH);

        return ResponseEntity.ok(productService.getProductsByDay(today.trim()));
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getProductStats() {
        Map<String, Long> stats = new HashMap<>();

        stats.put("total", (long) productService.getAllProduct().size());
        stats.put("cakes", productService.getCountByCategory("CAKE"));
        stats.put("drinks", productService.getCountByCategory("DRINK"));

        return ResponseEntity.ok(stats);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchProducts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String name) {
        return ResponseEntity.ok(productService.searchProducts(category, name));
    }
}