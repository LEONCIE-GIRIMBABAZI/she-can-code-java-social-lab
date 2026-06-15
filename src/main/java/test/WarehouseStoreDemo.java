package com.company.lab1.test;

import com.company.lab1.model.Product;
import com.company.lab1.service.WarehouseStore;

public class WarehouseStoreDemo {
    public static void main(String[] args) {
        WarehouseStore<Product> store = new WarehouseStore<>();

        Product laptop = new Product("P001", "Laptop", "Electronics", 1200.00);
        Product phone = new Product("P002", "Phone", "Electronics", 800.00);
        Product chair = new Product("P003", "Chair", "Furniture", 150.00);

        store.addItem(laptop);
        store.addItem(phone);
        store.addItem(chair);

        System.out.println("All products:");
        System.out.println(store.getAllItems());

        System.out.println("Electronics products:");
        System.out.println(store.findByCategory("Electronics"));

        store.removeItem("P002");

        System.out.println("After removing P002:");
        System.out.println(store.getAllItems());

        // This proves the generic constraint.
        // Uncommenting the line below will cause a compile-time error:
        // WarehouseStore<String> invalidStore = new WarehouseStore<>();
    }
}