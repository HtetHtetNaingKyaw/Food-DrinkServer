package fad.foodanddrink.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "order_toppings")
public class OrderTopping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "item_id")
    private OrderItem orderItem;

    private Long ingredient_id;
}