# 933. Number of Recent Calls

## Problem
Count the number of requests received within the
last 3000 milliseconds, including the current request.

## Approach: Queue

- Insert the current timestamp using offer().
- Remove timestamps older than t - 3000.
- Return the number of remaining timestamps.

## Complexity
- Amortized Time Complexity: O(1) per ping
- Space Complexity: O(n)

## Key Concept
A queue follows FIFO (First In, First Out).
The oldest timestamps are removed first.