package com.company.lab1.model;

public class Order {
    private final String orderId;
    private final OrderType type;
    private final String symbol;
    private final int quantity;
    private final double price;

    public Order(String orderId, OrderType type, String symbol, int quantity, double price) {
        this.orderId = orderId;
        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
    }

    public String getOrderId() {
        return orderId;
    }

    public OrderType getType() {
        return type;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", type=" + type +
                ", symbol='" + symbol + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                '}';
    }
}