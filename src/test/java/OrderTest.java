package com.mario.engine.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void newOrderHasFullRemainingQuantity() {
        // Arrange: create an Order (id, side, price, quantity, timestamp)
        // Assert: its remaining quantity equals the quantity you gave it

        Order ord = new Order(1000, Side.BUY, 100, 10 ,1000L);
        assertEquals(10, Order.getRemainingQuantity());
    }

    @Test
    void rejectsZeroQuantity() {
        // Assert that constructing an Order with quantity 0 throws IllegalArgumentException
    }

    @Test
    void rejectsNegativePrice() {
        // Same idea, with a negative price
    }
}