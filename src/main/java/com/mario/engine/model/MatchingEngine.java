package com.mario.engine.model;

import java.util.ArrayList;
import java.util.List;

public class MatchingEngine {
    private final OrderBook book = new OrderBook();

    public OrderBook getBook() {
        return book;
    }

    public List<Trade> submit(Order order) {
        List<Trade> trades = (order.getSide() == Side.BUY) ? matchBuy(order) : matchSell(order);

        if (order.getRemainingQuantity() > 0) {
            book.addOrder(order);
        }
        return trades;
    }

    private List<Trade> matchBuy(Order buy) {
        List<Trade> trades = new ArrayList<>();

        while (buy.getRemainingQuantity() > 0) {
            Order bestAsk = book.getBestAsk();
            if (bestAsk == null || bestAsk.getPrice() > buy.getPrice()) {
                break;
            }

            int qty = Math.min(buy.getRemainingQuantity(), bestAsk.getRemainingQuantity());
            trades.add(new Trade(buy.getId(), bestAsk.getId(), bestAsk.getPrice(), qty));
            buy.fill(qty);
            bestAsk.fill(qty);

            if (bestAsk.getRemainingQuantity() == 0) {
                book.pollBestAsk();
            }
        }
        return trades;
    }

    private List<Trade> matchSell(Order sell) {
        List<Trade> trades = new ArrayList<>();

        while (sell.getRemainingQuantity() > 0) {
            Order bestBid = book.getBestBid();
            if (bestBid == null || bestBid.getPrice() < sell.getPrice()) {
                break;
            }

            int qty = Math.min(sell.getRemainingQuantity(), bestBid.getRemainingQuantity());
            trades.add(new Trade(bestBid.getId(), sell.getId(), bestBid.getPrice(), qty));
            sell.fill(qty);
            bestBid.fill(qty);

            if (bestBid.getRemainingQuantity() == 0) {
                book.pollBestBid();
            }
        }
        return trades;
    }
}