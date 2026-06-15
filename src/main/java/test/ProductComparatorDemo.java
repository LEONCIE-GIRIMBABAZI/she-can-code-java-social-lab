package com.company.lab1.test;

import com.company.lab1.model.Product;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ProductComparatorDemo {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();

        products.add(new Product("P001", "Laptop", "Electronics", 1200.00));
        products.add(new Product("P002", "Phone", "Electronics", 800.00));
        products.add(new Product("P003", "Chair", "Furniture", 150.00));
        products.add(new Product("P004", "Desk", "Furniture", 300.00));
        products.add(new Product("P005", "Unknown Item", "Electronics", null));

        Comparator<Product> comparator = Comparator
                .comparing(Product::getCategory, Comparator.nullsLast(String::compareToIgnoreCase))
                .thenComparing(
                        Product::getPrice,
                        Comparator.nullsLast(Comparator.reverseOrder())
                );

        products.sort(comparator);

        System.out.println("Sorted products by category ASC, then price DESC:");
        for (Product product : products) {
            System.out.println(product);
        }
    }
}