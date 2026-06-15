package com.company.lab1.test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.TreeSet;

public class CollectionsBenchmarkDemo {
    private static final int TOTAL_SKUS = 1000;

    public static void main(String[] args) {
        benchmarkArrayList();
        benchmarkLinkedList();
        benchmarkHashSet();
        benchmarkTreeSet();

        System.out.println();
        System.out.println("Recommended structure for recently viewed products: LinkedList or ArrayList.");
        System.out.println("Best practical choice: LinkedList if removing old items from the front often.");
        System.out.println("If only displaying recent items and size is small, ArrayList is also fine.");
    }

    private static void benchmarkArrayList() {
        ArrayList<String> skus = new ArrayList<>();

        long startInsert = System.nanoTime();
        for (int i = 0; i < TOTAL_SKUS; i++) {
            skus.add("SKU-" + i);
        }
        long endInsert = System.nanoTime();

        long startLookup = System.nanoTime();
        skus.contains("SKU-500");
        long endLookup = System.nanoTime();

        long startIteration = System.nanoTime();
        for (String sku : skus) {
            String ignored = sku;
        }
        long endIteration = System.nanoTime();

        printResult("ArrayList", endInsert - startInsert, endLookup - startLookup, endIteration - startIteration);
    }

    private static void benchmarkLinkedList() {
        LinkedList<String> skus = new LinkedList<>();

        long startInsert = System.nanoTime();
        for (int i = 0; i < TOTAL_SKUS; i++) {
            skus.add("SKU-" + i);
        }
        long endInsert = System.nanoTime();

        long startLookup = System.nanoTime();
        skus.contains("SKU-500");
        long endLookup = System.nanoTime();

        long startIteration = System.nanoTime();
        for (String sku : skus) {
            String ignored = sku;
        }
        long endIteration = System.nanoTime();

        printResult("LinkedList", endInsert - startInsert, endLookup - startLookup, endIteration - startIteration);
    }

    private static void benchmarkHashSet() {
        HashSet<String> skus = new HashSet<>();

        long startInsert = System.nanoTime();
        for (int i = 0; i < TOTAL_SKUS; i++) {
            skus.add("SKU-" + i);
        }
        long endInsert = System.nanoTime();

        long startLookup = System.nanoTime();
        skus.contains("SKU-500");
        long endLookup = System.nanoTime();

        long startIteration = System.nanoTime();
        for (String sku : skus) {
            String ignored = sku;
        }
        long endIteration = System.nanoTime();

        printResult("HashSet", endInsert - startInsert, endLookup - startLookup, endIteration - startIteration);
    }

    private static void benchmarkTreeSet() {
        TreeSet<String> skus = new TreeSet<>();

        long startInsert = System.nanoTime();
        for (int i = 0; i < TOTAL_SKUS; i++) {
            skus.add("SKU-" + i);
        }
        long endInsert = System.nanoTime();

        long startLookup = System.nanoTime();
        skus.contains("SKU-500");
        long endLookup = System.nanoTime();

        long startIteration = System.nanoTime();
        for (String sku : skus) {
            String ignored = sku;
        }
        long endIteration = System.nanoTime();

        printResult("TreeSet", endInsert - startInsert, endLookup - startLookup, endIteration - startIteration);
    }

    private static void printResult(String collectionName, long insertTime, long lookupTime, long iterationTime) {
        System.out.println(collectionName);
        System.out.println("Insertion time: " + insertTime + " ns");
        System.out.println("Lookup time: " + lookupTime + " ns");
        System.out.println("Iteration time: " + iterationTime + " ns");
        System.out.println();
    }
}