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
        private Integer order_id;
        private String customer_name;
        private String address;
        private String phone;
        private Double total_amount;

        @Enumerated(EnumType.STRING)
        @Column(columnDefinition = "ENUM('Pending', 'Confirmed', 'Cancelled')")
        private OrderStatus status = OrderStatus.Pending;
        private LocalDateTime order_date = LocalDateTime.now();

        @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
        private List<OrderItem> items;
}
