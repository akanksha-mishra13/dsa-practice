# 84. Largest Rectangle in Histogram

## Problem
Given an array representing histogram bar heights,
find the largest rectangular area that can be formed.

## Approach: Monotonic Increasing Stack

- Store indices of histogram bars.
- Maintain increasing bar heights in the stack.
- When a smaller bar appears, pop taller bars.
- Calculate the rectangle using the popped height.
- Update the maximum area.

A zero-height sentinel at the end processes remaining bars.

## Complexity
- Time Complexity: O(n)
- Space Complexity: O(n)

## Key Concept
The stack helps find the nearest smaller boundaries
on both sides of each bar.