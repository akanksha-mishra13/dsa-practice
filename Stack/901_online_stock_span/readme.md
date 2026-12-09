# 901. Online Stock Span

## Problem
For each day's stock price, calculate the number of
consecutive days (including today) with prices less
than or equal to today's price.

## Approach: Monotonic Stack

- Store pairs of price and span.
- Start the current span at 1.
- Pop previous prices that are less than or equal
  to the current price.
- Add their stored spans to the current span.
- Push the current price and calculated span.

## Complexity
- Amortized Time Complexity: O(1) per next() call
- Space Complexity: O(n)

## Key Concept
A monotonic decreasing stack efficiently maintains
previous stock prices that can affect the current span.