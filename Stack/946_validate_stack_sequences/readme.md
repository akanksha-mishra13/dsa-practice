# 946. Validate Stack Sequences

## Problem
Given two integer arrays pushed and popped,
determine whether they could represent a valid
sequence of push and pop operations on a stack.

## Approach: Stack Simulation

- Traverse the pushed array.
- Push each element onto the stack.
- Whenever the stack top matches the next expected
  popped element, pop it.
- Continue until all pushed elements are processed.
- If every popped element is matched, return true.

## Complexity
- Time Complexity: O(n)
- Space Complexity: O(n)

## Key Concept
Simulate stack operations and check whether the
required pop sequence is possible.