package com.ecomm;

import java.util.ArrayList;
import java.util.List;

public class OrderService {

    private List<Order> orders = new ArrayList<>();
    private int nextOrderId = 1;

    private ProductService productService;

    public OrderService(ProductService productService) {
        this.productService = productService;
    }

    public void placeOrder(int userId, Cart cart) throws OutOfStockException {
        double total = 0;

        // Check stock and calculate total
        for (var entry : cart.getItems().entrySet()) {
            productService.reduceStock(entry.getKey(), entry.getValue()); 
            Product p = productService.getProduct(entry.getKey());
            total += p.getPrice() * entry.getValue();
        }

        // Create order
        orders.add(new Order(nextOrderId++, userId, total));
        cart.clear();
    }

    public List<Order> getAllOrders() {
        return orders;
    }
}
