package fad.foodanddrink.services;

import fad.foodanddrink.model.Ingredient;
import fad.foodanddrink.model.Product;
import fad.foodanddrink.model.ProductIngredient;
import fad.foodanddrink.repository.IngredientRepository;
import fad.foodanddrink.repository.ProductIngredientRepository;
import fad.foodanddrink.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class IngredientService {

    @Autowired
    private IngredientRepository repository;
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private IngredientRepository ingredientRepository;

    @Autowired
    private ProductIngredientRepository productIngredientRepository;

    public List<Ingredient> getAllIngredients() {
        return repository.findAll();
    }

    public Ingredient saveIngredient(Ingredient ingredient) {
        return repository.save(ingredient);
    }

    public List<Ingredient> getLowStockAlerts() {
        return repository.findLowStockIngredients();
    }

    public void deleteIngredient(Integer id) {
        repository.deleteById(id);
    }

        public void linkIngredient(Integer productId, Integer ingredientId, boolean isOptional) {
            // ID နဲ့ ရှာပြီး Entity တွေကို ယူမယ်
            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            Ingredient ingredient = ingredientRepository.findById(ingredientId)
                    .orElseThrow(() -> new RuntimeException("Ingredient not found"));

            // Bridge Table ထဲမှာ သွားသိမ်းမယ်
            ProductIngredient pi = new ProductIngredient();
            pi.setProduct(product);
            pi.setIngredient(ingredient);
            pi.setOptional(isOptional);

            productIngredientRepository.save(pi);
        }

        public List<ProductIngredient> getByProduct(Integer productId) {
            return productIngredientRepository.findByProductId(productId);
        }

    public void unlinkIngredient(Integer id) {
        if (!productIngredientRepository.existsById(id)) {
            throw new RuntimeException("Link not found");
        }
        productIngredientRepository.deleteById(id);
    }

}