# 622. Design Circular Queue

## Problem
Design a circular queue with a fixed capacity.

Support:
- enQueue()
- deQueue()
- Front()
- Rear()
- isEmpty()
- isFull()

## Approach: Circular Array

- Use an array of fixed capacity.
- Maintain front, rear, and size.
- Move rear using (rear + 1) % capacity.
- Move front using (front + 1) % capacity.
- Modulo allows the indices to wrap around.

## Complexity
- EnQueue: O(1)
- DeQueue: O(1)
- Front: O(1)
- Rear: O(1)
- Space: O(k)

## Key Concept
A circular queue reuses empty positions at the
beginning of the array instead of wasting space.