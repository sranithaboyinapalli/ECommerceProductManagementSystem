package com.ecomm;

public class Product {
    private int id;
    private String name;
    private double price;
    private int stockQty;

    public Product(int id, String name, double price, int stockQty) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQty = stockQty;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStockQty() { return stockQty; }

    public void setStockQty(int stockQty) { this.stockQty = stockQty; }
}
