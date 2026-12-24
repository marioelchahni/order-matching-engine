package com.mario.engine.model;

import java.util.Comparator;
import java.util.PriorityQueue;

public class OrderBook {
    private final PriorityQueue<Order> asks;
    private final PriorityQueue<Order> bids;
    public OrderBook() {
        Comparator<Order> askPriority = Comparator.comparing(Order::getPrice).thenComparing(Order::getTimestamp); // your turn
        Comparator<Order> bidPriority = Comparator.comparing(Order::getPrice).reversed().thenComparing(Order::getTimestamp); // your turn
        asks = new PriorityQueue<>(askPriority);
        bids = new PriorityQueue<>(bidPriority);
    }

    public void addOrder(Order order) {
        if(order.getSide() == Side.SELL){
            asks.add(order);
        }
        else if(order.getSide() == Side.BUY){
            bids.add(order);
        }
    }

    public Order getBestAsk() {
        return asks.peek();
    }

    public Order getBestBid() {
        return bids.peek();
    }

    public Order pollBestAsk() {
        return asks.poll();
    }

    public Order pollBestBid() {
        return bids.poll();
    }

}

