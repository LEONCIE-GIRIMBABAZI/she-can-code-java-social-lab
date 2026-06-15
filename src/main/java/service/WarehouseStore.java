package com.company.lab1.service;

import com.company.lab1.model.Product;

import java.util.ArrayList;
import java.util.List;

public class WarehouseStore<T extends Product> {
    private final List<T> items = new ArrayList<>();

    public void addItem(T item) {
        items.add(item);
    }

    public boolean removeItem(String id) {
        return items.removeIf(item -> item.getId().equals(id));
    }

    public List<T> findByCategory(String category) {
        List<T> result = new ArrayList<>();

        for (T item : items) {
            if (item.getCategory().equalsIgnoreCase(category)) {
                result.add(item);
            }
        }

        return result;
    }

    public List<T> getAllItems() {
        return new ArrayList<>(items);
    }

    public int size() {
        return items.size();
    }
}