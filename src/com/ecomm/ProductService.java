package com.ecomm;

import java.util.ArrayList;
import java.util.List;

public class ProductService {

    private List<Product> products = new ArrayList<>();
    private int nextId = 1;

    public void addProduct(String name, double price, int stockQty) {
        products.add(new Product(nextId++, name, price, stockQty));
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product getProduct(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void reduceStock(int productId, int qty) throws OutOfStockException {
        Product p = getProduct(productId);
        if (p == null) return;

        if (p.getStockQty() < qty)
            throw new OutOfStockException("Not enough stock!");

        p.setStockQty(p.getStockQty() - qty);
    }
}
