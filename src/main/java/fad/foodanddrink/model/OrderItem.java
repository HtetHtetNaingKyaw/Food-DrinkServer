package fad.foodanddrink.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "order_items")
@Data
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long item_id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    private Long product_id;
    private Integer quantity;

    @OneToMany(mappedBy = "orderItem", cascade = CascadeType.ALL)
    private List<OrderTopping> toppings;
}