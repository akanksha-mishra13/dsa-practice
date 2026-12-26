# 703. Kth Largest Element in a Stream

## Problem
Design a class that continuously receives integers
and returns the kth largest element after each insertion.

## Approach: Min Heap

- Maintain a min heap of at most k elements.
- Insert every new number into the heap.
- If the heap size exceeds k, remove its smallest value.
- The heap contains the k largest values seen so far.
- The heap top is the kth largest element.

## Complexity
- Add: O(log k)
- Space Complexity: O(k)

## Key Concept
A min heap of size k efficiently tracks the kth
largest element in a changing stream.