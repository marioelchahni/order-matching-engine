package com.mario.engine.model;

public record Trade(int buyOrderId, int sellOrderId, int price, int quantity) {
        public Trade {
            if (quantity <= 0) throw new IllegalArgumentException("...");
        }
    }

