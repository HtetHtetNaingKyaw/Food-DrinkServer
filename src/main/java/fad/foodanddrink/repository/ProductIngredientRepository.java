package fad.foodanddrink.repository;

import fad.foodanddrink.model.ProductIngredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductIngredientRepository extends JpaRepository<ProductIngredient, Integer> {
    @Query("SELECT pi FROM ProductIngredient pi WHERE pi.product.productId = :productId")
    List<ProductIngredient> findByProductId(Integer productId);
}