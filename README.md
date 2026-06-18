# Lab 03 - Observer Design Pattern

**Course:** Tools for Software Development - ESIEA Summer 2025  
**Student:** JAVAID Omer  
**Pattern:** Behavioral - Observer (Publisher/Subscriber)

## Problem
E-commerce application where an `Order` notifies a `PriceObserver` and a `QuantityObserver` when updated.

## Structure
- `Order` — Publisher/Observable
- `OrderObserver` — Observer interface
- `PriceObserver` — Applies $20 discount when order cost > $200
- `QuantityObserver` — Free shipping when item count > 5
- `Main` — Driver/Client
