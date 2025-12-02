package com.ecomm;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        ProductService productService = new ProductService();
        CartService cartService = new CartService(productService);
        OrderService orderService = new OrderService(productService);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== E-COMMERCE (NO DATABASE) =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Add to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Checkout");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            int choice = Integer.parseInt(sc.nextLine());

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Product Name: ");
                        String name = sc.nextLine();
                        System.out.print("Price: ");
                        double price = Double.parseDouble(sc.nextLine());
                        System.out.print("Stock Qty: ");
                        int stock = Integer.parseInt(sc.nextLine());
                        productService.addProduct(name, price, stock);
                        System.out.println("Product added!");
                    }

                    case 2 -> {
                        System.out.println("\nPRODUCTS:");
                        for (Product p : productService.getAllProducts()) {
                            System.out.println(
                                p.getId() + " | " + p.getName() +
                                " | ₹" + p.getPrice() +
                                " | stock:" + p.getStockQty()
                            );
                        }
                    }

                    case 3 -> {
                        System.out.print("Enter Product ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter Qty: ");
                        int qty = Integer.parseInt(sc.nextLine());
                        cartService.addToCart(id, qty);
                        System.out.println("Added to cart!");
                    }

                    case 4 -> {
                        System.out.println("Cart: " + cartService.getCart().getItems());
                        System.out.println("Total: ₹" + cartService.calculateTotal());
                    }

                    case 5 -> {
                        orderService.placeOrder(1, cartService.getCart());
                        System.out.println("Checkout Complete! Order placed.");
                    }

                    case 0 -> {
                        System.out.println("Goodbye!");
                        return;
                    }

                    default -> System.out.println("Invalid option!");
                }
            }
            catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }
}
