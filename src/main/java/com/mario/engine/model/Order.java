package com.mario.engine.model;

public class Order {
    private final int id;
    private final Side side;
    private final int price;
    private int remainingQuantity;
    private final long timestamp;

    public Order(int id, Side side, int price, int quantity, long timestamp) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be Positive");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be Positive");
        }

        this.id = id;
        this.side = side;
        this.price = price;
        this.remainingQuantity = quantity;
        this.timestamp = timestamp;


    }

    public int getId() {
        return id;
    }

    public Side getSide() {
        return side;
    }

    public int getPrice() {
        return price;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public int getRemainingQuantity() {
        return remainingQuantity;
    }

    public void fill(int qty){
        if(qty > remainingQuantity || qty<0){
            throw new IllegalArgumentException("Invalid fill quantity:" + qty);
        }
        remainingQuantity-=qty;

    }
}
