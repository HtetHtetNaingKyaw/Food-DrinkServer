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
        // 1. Order အရင်သိမ်းမယ်
        Order order = new Order();
        order.setCustomerName(request.customerName);
        order.setAddress(request.address);
        order.setPhone(request.phone);
        order.setPaymentMethod(request.paymentMethod);
        order.setTotalAmount(request.totalAmount);

        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderRequest.ItemRequest itemReq : request.items) {
            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProductId(itemReq.productId);
            item.setQuantity(itemReq.quantity);


            List<OrderTopping> toppings = new ArrayList<>();
            for (Long toppingId : itemReq.toppingIds) {
                OrderTopping topping = new OrderTopping();
                topping.setOrderItem(item);
                topping.setIngredientId(toppingId);
                toppings.add(topping);
            }
            item.setToppings(toppings);
            orderItems.add(item);
        }

        order.setItems(orderItems);
        return orderRepo.save(order); // Cascade.ALL ကြောင့် တစ်ခါတည်း အကုန်သိမ်းသွားမယ်
    }
}
