package com.company.lab1.test;

import com.company.lab1.concurrency.OrderBook;
import com.company.lab1.model.Order;
import com.company.lab1.model.OrderType;

import java.util.ArrayList;
import java.util.List;

public class OrderBookDemo {
    private static final int THREAD_COUNT = 10;
    private static final int ORDERS_PER_THREAD = 100;

    public static void main(String[] args) throws InterruptedException {
        OrderBook orderBook = new OrderBook();
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < THREAD_COUNT; i++) {
            int threadNumber = i;

            Thread buyerThread = new Thread(() -> {
                for (int j = 0; j < ORDERS_PER_THREAD; j++) {
                    Order order = new Order(
                            "BUY-" + threadNumber + "-" + j,
                            OrderType.BUY,
                            "AAPL",
                            10,
                            150.00
                    );

                    orderBook.addOrder(order);
                }
            });

            Thread sellerThread = new Thread(() -> {
                for (int j = 0; j < ORDERS_PER_THREAD; j++) {
                    Order order = new Order(
                            "SELL-" + threadNumber + "-" + j,
                            OrderType.SELL,
                            "AAPL",
                            10,
                            149.50
                    );

                    orderBook.addOrder(order);
                }
            });

            threads.add(buyerThread);
            threads.add(sellerThread);
        }

        for (Thread thread : threads) {
            thread.start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        orderBook.matchOrders();

        int totalBuyOrders = THREAD_COUNT * ORDERS_PER_THREAD;
        int totalSellOrders = THREAD_COUNT * ORDERS_PER_THREAD;
        int totalOrdersCreated = totalBuyOrders + totalSellOrders;
        int totalMatchedOrders = orderBook.getMatchCount() * 2;
        int totalRemainingOrders = orderBook.getTotalRemainingOrders();

        System.out.println("Total buy orders created: " + totalBuyOrders);
        System.out.println("Total sell orders created: " + totalSellOrders);
        System.out.println("Total orders created: " + totalOrdersCreated);
        System.out.println("Total matches: " + orderBook.getMatchCount());
        System.out.println("Total matched orders: " + totalMatchedOrders);
        System.out.println("Total remaining orders: " + totalRemainingOrders);

        if (totalOrdersCreated == totalMatchedOrders + totalRemainingOrders) {
            System.out.println("Test passed: no orders were lost.");
        } else {
            System.out.println("Test failed: some orders were lost.");
        }
    }
}