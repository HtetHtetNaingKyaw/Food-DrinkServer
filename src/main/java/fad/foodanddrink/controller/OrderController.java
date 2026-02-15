package fad.foodanddrink.controller;

import fad.foodanddrink.config.OrderRequest;
import fad.foodanddrink.model.Order;
import fad.foodanddrink.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest request) {

        if (request.items == null || request.items.isEmpty()) {
            return ResponseEntity.badRequest().body("Error: Cart is empty!");
        }

        try {
            Order savedOrder = orderService.placeOrder(request);
            return ResponseEntity.status(201).body(savedOrder);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Order creation failed: " + e.getMessage());
        }
    }
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }
}