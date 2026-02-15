package fad.foodanddrink.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "order_toppings")
public class OrderTopping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "item_id")
    private OrderItem orderItem;

    private Integer ingredient_id;
}