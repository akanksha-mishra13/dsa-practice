# 239. Sliding Window Maximum

## Problem
Given an array and a window size k, return the maximum
element in every contiguous window of size k.

## Approach: Monotonic Deque

- Store indices in a decreasing deque.
- Remove indices that are outside the current window.
- Remove smaller elements from the back.
- The front always contains the maximum element's index.
- Record the maximum once the window reaches size k.

## Complexity
- Time Complexity: O(n)
- Space Complexity: O(k)

## Key Concept
A monotonic deque maintains useful candidates for
the maximum of each sliding window.