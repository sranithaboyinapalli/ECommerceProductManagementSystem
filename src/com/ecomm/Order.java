package com.ecomm;

public class Order {
    private int id;
    private int userId;
    private double total;

    public Order(int id, int userId, double total) {
        this.id = id;
        this.userId = userId;
        this.total = total;
    }

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public double getTotal() { return total; }
}
