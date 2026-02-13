package fad.foodanddrink.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "products")
@EntityListeners(AuditingEntityListener.class) // ဒါ ထည့်မှ Date တွေ အော်တိုဝင်မှာပါ
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Integer productId;

    @NotBlank(message = "Product name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Category is required")
    @Column(nullable = false)
    private String category;

    @NotNull(message = "Base price is required")
    @Positive(message = "Price must be greater than zero")
    @Column(name = "base_price", nullable = false)
    private Double basePrice;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "product_availabledays",
            joinColumns = @JoinColumn(name = "product_id") // Foreign Key column
    )
    @Column(name = "available_day")
    private List<String> availableDays;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "product_images",
            joinColumns = @JoinColumn(name = "product_id")
    )
    @Column(name = "image_data", columnDefinition = "LONGBLOB")
    private List<byte[]> images;
    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime created_at;

    @LastModifiedDate
    private LocalDateTime updated_at;
    public Product() {}

    // Getters and Setters
    public LocalDateTime getCreatedAt() { return created_at; }
    public void setCreatedAt(LocalDateTime createdAt) { this.created_at = createdAt; }

    public LocalDateTime getUpdatedAt() { return updated_at; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updated_at = updatedAt; }
    public int getId() { return productId; }
    public void setId(int id) { this.productId = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Double getBasePrice() { return basePrice; }
    public void setBasePrice(Double basePrice) { this.basePrice = basePrice; }
    public List<byte[]> getImages() { return images; }
    public void setImages(List<byte[]> images) { this.images = images; }
    public List<String> getAvailableDays() { return availableDays; }
    public void setAvailableDays(List<String> available_day) { this.availableDays = available_day; }
}