package com.mario.engine.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TradeTest {

    @Test
    void storesPriceAndQuantity() {
        // TODO: create a Trade (buyOrderId, sellOrderId, price, quantity)
        // TODO: assert price() returns the price you passed
        // TODO: assert quantity() returns the quantity you passed
        Trade trade = new Trade(100, 2, 150, 10);
        assertEquals(150, trade.price());
        assertEquals(10,trade.quantity());
    }


    @Test
    void tradesWithSameValuesAreEqual() {
        // TODO: create two Trades with identical values
        // TODO: assertEquals(trade1, trade2)
        Trade trade = new Trade(100,2,150,10);
        Trade trade1 = new Trade(100,2,150,10);
        assertEquals(trade, trade1);
    }

    @Test
    void rejectsNonPositiveQuantity() {
        // TODO: assertThrows IllegalArgumentException when quantity is 0
        assertThrows(IllegalArgumentException.class, () -> new Trade(100,2,150,0));
    }
}