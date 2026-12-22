package com.mario.engine.model;

public class Order {
    int id;
    Side side;
    int price;
    int quantity;
    long l;

    public Order(int id, Side side, int price, int quantity, long l) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be Positive");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price must be Positive");
        }

        this.id = id;
        this.side = side;
        this.price = price;
        this.quantity = quantity;
        this.l = l;


    }

    public int getRemainingQuantity() {
        return quantity;
    }
}
