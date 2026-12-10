# 225. Implement Stack using Queues

## Problem
Implement a LIFO stack using queue operations.

Support:
- push()
- pop()
- top()
- empty()

## Approach: Single Queue

- Insert the new element at the rear.
- Rotate all previous elements behind the new element.
- The newest element becomes the front.
- Remove and access elements from the front.

## Complexity
- Push: O(n)
- Pop: O(1)
- Top: O(1)
- Empty: O(1)
- Space: O(n)

## Key Concept
Rotating a queue after insertion simulates
the LIFO behavior of a stack.