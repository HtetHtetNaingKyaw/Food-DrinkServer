package fad.foodanddrink.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "ingredients")
@Data
public class Ingredient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ingredient_id")
    private Integer ingredient_id;

    private String name;

    @Column(name = "stock_level")
    private Double stockLevel;

    @Column(name = "low_threshold")
    private Integer lowThreshold;

    @Column(name = "price_addon")
    private Double priceAddon;
}