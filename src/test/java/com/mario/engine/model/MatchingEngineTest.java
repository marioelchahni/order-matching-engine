package com.mario.engine.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

    class MatchingEngineTest {
        private final MatchingEngine engine = new MatchingEngine();

        @Test
        void samePriceProducesOneTradeAndEmptiesBook() {
            engine.submit(new Order(1, Side.SELL, 100, 10, 1000L));
            List<Trade> trades = engine.submit(new Order(2, Side.BUY, 100, 10, 2000L));

            assertEquals(List.of(new Trade(2, 1, 100, 10)), trades);
            assertNull(engine.getBook().getBestAsk());
            assertNull(engine.getBook().getBestBid());
        }

        @Test
        void noTradeWhenPricesDoNotCross() {
            Order sell = new Order(1, Side.SELL, 100, 10, 1000L);
            Order buy = new Order(2, Side.BUY, 99, 10, 2000L);
            engine.submit(sell);

            assertTrue(engine.submit(buy).isEmpty());
            assertEquals(sell, engine.getBook().getBestAsk());
            assertEquals(buy, engine.getBook().getBestBid());
        }

        @Test
        void partialFillLeavesRemainderInBook() {
            engine.submit(new Order(1, Side.SELL, 100, 4, 1000L));
            List<Trade> trades = engine.submit(new Order(2, Side.BUY, 100, 10, 2000L));

            assertEquals(List.of(new Trade(2, 1, 100, 4)), trades);
            assertEquals(6, engine.getBook().getBestBid().getRemainingQuantity());
        }

        @Test
        void buySweepsSeveralPriceLevelsCheapestFirst() {
            engine.submit(new Order(1, Side.SELL, 102, 5, 1000L));
            engine.submit(new Order(2, Side.SELL, 100, 3, 2000L));
            engine.submit(new Order(3, Side.SELL, 101, 3, 3000L));
            List<Trade> trades = engine.submit(new Order(4, Side.BUY, 102, 10, 4000L));

            assertEquals(List.of(
                    new Trade(4, 2, 100, 3),
                    new Trade(4, 3, 101, 3),
                    new Trade(4, 1, 102, 4)), trades);
            assertEquals(1, engine.getBook().getBestAsk().getRemainingQuantity());
        }

        @Test
        void earlierOrderFillsFirstAtSamePrice() {
            engine.submit(new Order(1, Side.SELL, 100, 5, 2000L));
            engine.submit(new Order(2, Side.SELL, 100, 5, 1000L));
            List<Trade> trades = engine.submit(new Order(3, Side.BUY, 100, 5, 3000L));

            assertEquals(List.of(new Trade(3, 2, 100, 5)), trades);
        }

        @Test
        void incomingSellTradesAtWaitingBuyersPrice() {
            engine.submit(new Order(1, Side.BUY, 102, 10, 1000L));
            List<Trade> trades = engine.submit(new Order(2, Side.SELL, 100, 10, 2000L));

            assertEquals(List.of(new Trade(1, 2, 102, 10)), trades);
        }
    }

