package com.company.lab1.concurrency;

import com.company.lab1.model.MatchResult;
import com.company.lab1.model.Order;
import com.company.lab1.model.OrderType;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantLock;

public class OrderBook {
    private final Queue<Order> buyOrders = new ConcurrentLinkedQueue<>();
    private final Queue<Order> sellOrders = new ConcurrentLinkedQueue<>();
    private final List<MatchResult> matches = new ArrayList<>();
    private final ReentrantLock lock = new ReentrantLock();

    public void addOrder(Order order) {
        lock.lock();
        try {
            if (order.getType() == OrderType.BUY) {
                buyOrders.add(order);
            } else {
                sellOrders.add(order);
            }
        } finally {
            lock.unlock();
        }
    }

    public List<MatchResult> matchOrders() {
        lock.lock();
        try {
            List<MatchResult> newMatches = new ArrayList<>();

            while (!buyOrders.isEmpty() && !sellOrders.isEmpty()) {
                Order buyOrder = buyOrders.poll();
                Order sellOrder = sellOrders.poll();

                int matchedQuantity = Math.min(buyOrder.getQuantity(), sellOrder.getQuantity());
                double matchedPrice = sellOrder.getPrice();

                MatchResult result = new MatchResult(
                        buyOrder,
                        sellOrder,
                        matchedQuantity,
                        matchedPrice
                );

                newMatches.add(result);
                matches.add(result);
            }

            return newMatches;
        } finally {
            lock.unlock();
        }
    }

    public int getBuyOrderCount() {
        return buyOrders.size();
    }

    public int getSellOrderCount() {
        return sellOrders.size();
    }

    public int getMatchCount() {
        return matches.size();
    }

    public int getTotalRemainingOrders() {
        return buyOrders.size() + sellOrders.size();
    }
}