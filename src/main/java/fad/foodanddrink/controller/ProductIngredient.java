package fad.foodanddrink.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/product-ingredients")
@CrossOrigin("*")
public class ProductIngredient {

    @Autowired
    private fad.foodanddrink.services.IngredientService piService;

    @PostMapping("/link")
    public void link(@RequestBody Map<String, Object> payload) {
        Integer productId = Integer.valueOf(payload.get("productId").toString());
        Integer ingredientId = Integer.valueOf(payload.get("ingredientId").toString());
        boolean optional = (boolean) payload.get("optional");

        piService.linkIngredient(productId, ingredientId, optional);
    }

    @GetMapping("/{productId}")
    public List<fad.foodanddrink.model.ProductIngredient> getLinked(@PathVariable Integer productId) {
        return piService.getByProduct(productId);
    }

    @DeleteMapping("/unlink/{id}")
    public void unlink(@PathVariable Integer id) {
        piService.unlinkIngredient(id);
    }
}