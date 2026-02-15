package fad.foodanddrink.controller;

import fad.foodanddrink.model.Ingredient;
import fad.foodanddrink.services.IngredientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/ingredients")
@CrossOrigin(origins = "http://localhost:5173")
public class IngredientController {

    @Autowired
    private IngredientService service;

    // GET: /api/admin/ingredients (All List)
    @GetMapping
    public List<Ingredient> getAll() {
        return service.getAllIngredients();
    }

    // POST: /api/admin/ingredients (Add New)
    @PostMapping
    public Ingredient add(@RequestBody Ingredient ingredient) {
        return service.saveIngredient(ingredient);
    }

    // GET: /api/admin/ingredients/low-stock (Alert List)
    @GetMapping("/low-stock")
    public List<Ingredient> getLowStock() {
        return service.getLowStockAlerts();
    }

    // DELETE: /api/admin/ingredients/9
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id) {
        service.deleteIngredient(id);
        return "Ingredient Deleted Successfully";
    }
}