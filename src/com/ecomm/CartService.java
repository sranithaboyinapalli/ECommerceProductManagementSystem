package com.ecomm;

public class CartService {

    private Cart cart = new Cart();
    private ProductService productService;

    public CartService(ProductService productService) {
        this.productService = productService;
    }

    public void addToCart(int productId, int qty) {
        cart.addItem(productId, qty);
    }

    public Cart getCart() {
        return cart;
    }

    public double calculateTotal() {
        double total = 0;

        for (var entry : cart.getItems().entrySet()) {
            Product p = productService.getProduct(entry.getKey());
            if (p != null) {
                total += p.getPrice() * entry.getValue();
            }
        }

        return total;
    }
}
