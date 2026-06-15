package com.company.lab1.model;

public class MatchResult {
    private final Order buyOrder;
    private final Order sellOrder;
    private final int matchedQuantity;
    private final double matchedPrice;

    public MatchResult(Order buyOrder, Order sellOrder, int matchedQuantity, double matchedPrice) {
        this.buyOrder = buyOrder;
        this.sellOrder = sellOrder;
        this.matchedQuantity = matchedQuantity;
        this.matchedPrice = matchedPrice;
    }

    public Order getBuyOrder() {
        return buyOrder;
    }

    public Order getSellOrder() {
        return sellOrder;
    }

    public int getMatchedQuantity() {
        return matchedQuantity;
    }

    public double getMatchedPrice() {
        return matchedPrice;
    }

    @Override
    public String toString() {
        return "MatchResult{" +
                "buyOrder=" + buyOrder.getOrderId() +
                ", sellOrder=" + sellOrder.getOrderId() +
                ", matchedQuantity=" + matchedQuantity +
                ", matchedPrice=" + matchedPrice +
                '}';
    }
}