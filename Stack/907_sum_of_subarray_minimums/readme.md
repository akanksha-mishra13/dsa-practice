# 907. Sum of Subarray Minimums

## Problem
Find the sum of the minimum element of every
possible non-empty subarray.

Return the answer modulo 1,000,000,007.

## Approach: Monotonic Increasing Stack

- Find the previous smaller-or-equal boundary.
- Find the next strictly smaller boundary.
- Calculate how many subarrays use each element
  as their minimum.
- Multiply the element by its contribution count.
- Add all contributions modulo 1,000,000,007.

## Complexity
- Time Complexity: O(n)
- Space Complexity: O(n)

## Key Concept
Contribution counting avoids generating every
possible subarray.