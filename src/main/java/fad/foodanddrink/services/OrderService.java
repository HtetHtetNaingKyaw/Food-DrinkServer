package fad.foodanddrink.services;

import fad.foodanddrink.config.OrderRequest;
import fad.foodanddrink.model.Order;
import fad.foodanddrink.model.OrderItem;
import fad.foodanddrink.model.OrderTopping;
import fad.foodanddrink.repository.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepo;

    @Transactional
    public Order placeOrder(OrderRequest request) {
        Order order = new Order();

        order.setCustomer_name(request.customerName);
        order.setAddress(request.address);
        order.setPhone(request.phone);
        order.setTotal_amount(request.totalAmount);

        List<OrderItem> orderItems = new ArrayList<>();

        if (request.items != null) {
            for (OrderRequest.ItemRequest itemReq : request.items) {
                OrderItem item = new OrderItem();
                item.setOrder(order);
                item.setProduct_id(itemReq.productId);
                item.setQuantity(itemReq.quantity);

                List<OrderTopping> toppings = new ArrayList<>();
                // ၄။ Topping IDs တွေကို Loop ပတ်မယ်
                if (itemReq.toppingIds != null) {
                    for (Integer toppingId : itemReq.toppingIds) {
                        OrderTopping topping = new OrderTopping();
                        topping.setOrderItem(item);
                        topping.setIngredient_id(toppingId);
                        toppings.add(topping);
                    }
                }
                item.setToppings(toppings);
                orderItems.add(item);
            }
        }

        order.setItems(orderItems);

        return orderRepo.save(order);
    }
    public List<Order> getAllOrders() {
        return orderRepo.findAllOrdersSorted();
    }
}