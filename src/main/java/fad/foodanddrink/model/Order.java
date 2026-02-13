package fad.foodanddrink.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
public class Order {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long orderId;
        private String customerName;
        private String address;
        private String phone;
        private String paymentMethod;
        private String transactionImage;
        private Double totalAmount;
        private String status = "PENDING";
        private LocalDateTime orderDate = LocalDateTime.now();

        @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
        private List<OrderItem> items;
}
