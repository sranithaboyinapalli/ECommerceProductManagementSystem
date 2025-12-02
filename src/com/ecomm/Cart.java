package com.ecomm;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<Integer, Integer> items = new HashMap<>();

    public void addItem(int productId, int qty) {
        items.put(productId, items.getOrDefault(productId, 0) + qty);
    }

    public Map<Integer, Integer> getItems() {
        return items;
    }

    public void clear() {
        items.clear();
    }
}
