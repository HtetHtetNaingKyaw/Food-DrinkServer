package fad.foodanddrink.config;

import java.util.List;

public class OrderRequest {
    public String customerName;
    public String address;
    public String phone;
    public Double totalAmount;
    public List<ItemRequest> items;

    public static class ItemRequest {
        public Integer productId;
        public Integer quantity;
        public List<Integer> toppingIds; // [1, 5, 8]
    }
}