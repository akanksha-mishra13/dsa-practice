# 232. Implement Queue using Stacks

## Problem
Implement a FIFO queue using only stack operations.

Support:
- push()
- pop()
- peek()
- empty()

## Approach: Two Stacks

- Input stack stores newly inserted elements.
- Output stack provides elements in FIFO order.
- When output is empty, transfer all elements
  from input to output.
- Pop or peek from output.

## Complexity
- Push: O(1)
- Pop: Amortized O(1)
- Peek: Amortized O(1)
- Empty: O(1)
- Space: O(n)

## Key Concept
Two stacks can reverse the element order and
simulate queue behavior.