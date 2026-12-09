# 42. Trapping Rain Water

## Problem
Given an array representing elevation heights,
calculate how much rainwater can be trapped.

## Approach: Monotonic Stack

- Store indices of bars in a stack.
- When the current bar is taller than the stack top,
  pop the bottom of a possible water container.
- If a left boundary exists, calculate:
  - Width between left and right boundaries.
  - Bounded height using the shorter boundary.
- Add the trapped water to the answer.

## Complexity
- Time Complexity: O(n)
- Space Complexity: O(n)

## Key Concept
Water is trapped when a shorter bar is surrounded
by taller boundaries on both sides.