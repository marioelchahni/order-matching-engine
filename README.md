# Order Matching Engine

A limit order matching engine in Java 21. Orders match by price-time
priority: best price first, then earliest timestamp.

## Design
- `OrderBook` keeps bids and asks in two priority queues
- `MatchingEngine` matches incoming orders and supports partial fills
- Trades execute at the waiting order's price
- `Trade` is an immutable record; `Order` is a class because its
  remaining quantity changes

## Run the tests
Requires JDK 21 and Maven: `mvn test`

## Limitations
No order cancellation, market orders, persistence or thread safety yet.