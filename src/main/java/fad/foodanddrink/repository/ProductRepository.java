package fad.foodanddrink.repository;

import fad.foodanddrink.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    @Query("SELECT p FROM Product p JOIN p.availableDays d WHERE LOWER(TRIM(d)) = LOWER(TRIM(:day))")
    List<Product> findByAvailableDay(@Param("day") String day);

    List<Product> findAllByOrderByIdDesc();
    long countByCategory(String category);

    List<Product> findByCategoryOrderByIdDesc(String category);

    List<Product> findByNameContainingIgnoreCaseOrderByIdDesc(String name);

    List<Product> findByCategoryAndNameContainingIgnoreCaseOrderByIdDesc(String category, String name);
}