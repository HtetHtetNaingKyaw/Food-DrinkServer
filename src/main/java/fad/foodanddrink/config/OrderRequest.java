package fad.foodanddrink.config;

import java.util.List;

public class OrderRequest {
    public String customerName;
    public String address;
    public String phone;
    public String paymentMethod;
    public String transactionImage;
    public Double totalAmount;
    public List<ItemRequest> items;

    public static class ItemRequest {
        public Long productId;
        public Integer quantity;
        public List<Long> toppingIds; // [1, 5, 8]
    }
}