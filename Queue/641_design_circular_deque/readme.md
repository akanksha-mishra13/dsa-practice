# 641. Design Circular Deque

## Problem
Design a double-ended queue with fixed capacity.

Support:
- Insert at front
- Insert at rear
- Delete from front
- Delete from rear
- Get front and rear values
- Check empty and full

## Approach: Circular Array

- Use an array of fixed capacity.
- Maintain front, rear, size, and capacity.
- Use modulo arithmetic to wrap indices.
- Update front and rear according to insertion
  or deletion direction.
- Prevent insertion when full and deletion when empty.

## Complexity
- Insert Front: O(1)
- Insert Last: O(1)
- Delete Front: O(1)
- Delete Last: O(1)
- Get Front / Rear: O(1)
- Space Complexity: O(k)

## Key Concept
A deque allows insertion and deletion at both ends.
A circular array supports these operations efficiently.