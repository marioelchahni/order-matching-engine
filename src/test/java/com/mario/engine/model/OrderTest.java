package com.mario.engine.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void newOrderHasFullRemainingQuantity() {
        Order ord = new Order(1000, Side.BUY, 100, 10 ,1000L);
        assertEquals(10, ord.getRemainingQuantity());
    }

    @Test
    void rejectsZeroQuantity() {
        assertThrows(IllegalArgumentException.class, () -> new Order(1000, Side.BUY, 100 , 0 ,1000L));

    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> new Order(1000,Side.BUY, -200, 10, 1000L));
    }
}