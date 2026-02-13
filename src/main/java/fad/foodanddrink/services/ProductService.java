package fad.foodanddrink.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import fad.foodanddrink.model.Product;
import fad.foodanddrink.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    // Create & Update Logic
    @Transactional
    public Product saveProduct(String productJson, MultipartFile[] imageFiles) throws IOException {
        Product product = objectMapper.readValue(productJson, Product.class);
        processImages(product, imageFiles);

        if (!"CAKE".equalsIgnoreCase(product.getCategory())) {
            product.setAvailableDays(null);
        }
        return productRepository.save(product);
    }

    public List<Product> getAllProduct() {
        return productRepository.findAllByOrderByIdDesc();
    }

    public long getCountByCategory(String category) {
        return productRepository.countByCategory(category);
    }

    public Product getProductById(int id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product updateProduct(int id, String productJson, MultipartFile[] imageFiles) throws IOException {
        Product existingProduct = getProductById(id);
        Product updatedInfo = objectMapper.readValue(productJson, Product.class);

        existingProduct.setName(updatedInfo.getName());
        existingProduct.setCategory(updatedInfo.getCategory());
        existingProduct.setBasePrice(updatedInfo.getBasePrice());
        existingProduct.setAvailableDays(updatedInfo.getAvailableDays());

        // ပုံအသစ်တွေ ပါလာမှသာ အစားထိုးမယ်
        if (imageFiles != null && imageFiles.length > 0) {
            processImages(existingProduct, imageFiles);
        }

        return productRepository.save(existingProduct);
    }

    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

    // Helper method to convert MultipartFiles to Byte Arrays
    private void processImages(Product product, MultipartFile[] imageFiles) throws IOException {
        List<byte[]> imageDataList = new ArrayList<>();
        for (MultipartFile file : imageFiles) {
            if (!file.isEmpty()) {
                imageDataList.add(file.getBytes());
            }
        }
        product.setImages(imageDataList);
    }

    public List<Product> getProductsByDay(String day) {
        System.out.println("Searching products for day: '" + day + "'");
        List<Product> products = productRepository.findByAvailableDay(day);
        if (products.isEmpty()) {
            return new ArrayList<>();
        }
        return products;
    }

    public List<Product> searchProducts(String category, String name) {
        if (category != null && name != null) {
            return productRepository.findByCategoryAndNameContainingIgnoreCaseOrderByIdDesc(category, name);
        } else if (category != null) {
            return productRepository.findByCategoryOrderByIdDesc(category);
        } else if (name != null) {
            return productRepository.findByNameContainingIgnoreCaseOrderByIdDesc(name);
        }
        return productRepository.findAllByOrderByIdDesc();
    }

}