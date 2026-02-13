package fad.foodanddrink.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "product_ingredients")
@Data
public class ProductIngredient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "ingredient_id")
    private Ingredient ingredient;

    @Column(name = "is_optional")
    private boolean isOptional; // true ဆိုရင် User က Topping အနေနဲ့ ရွေးလို့ရမယ်
}