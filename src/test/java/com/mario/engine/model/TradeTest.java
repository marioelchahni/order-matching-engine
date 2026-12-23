package com.mario.engine.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TradeTest {

    @Test
    void storesPriceAndQuantity() {
        Trade trade = new Trade(100, 2, 150, 10);
        assertEquals(150, trade.price());
        assertEquals(10,trade.quantity());
    }


    @Test
    void tradesWithSameValuesAreEqual() {
        Trade trade1 = new Trade(100,2,150,10);
        Trade trade2 = new Trade(100,2,150,10);
        assertEquals(trade1, trade2);
    }

    @Test
    void rejectsNonPositiveQuantity() {
        assertThrows(IllegalArgumentException.class, () -> new Trade(100,2,150,0));
    }
}