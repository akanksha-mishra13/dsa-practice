# 542. 01 Matrix

## Problem
Given a binary matrix, find the distance of each cell
containing 1 to its nearest cell containing 0.

Distance is measured using adjacent horizontal and
vertical cells.

## Approach: Multi-source BFS

- Insert every zero cell into the queue.
- Mark cells containing 1 as unvisited.
- Start BFS from all zero cells simultaneously.
- Visit each unvisited neighbor.
- Assign its distance as the current distance + 1.
- Add the neighbor to the queue.

## Complexity
- Time Complexity: O(m × n)
- Space Complexity: O(m × n)

## Key Concept
Starting BFS from every zero finds the nearest zero
for all cells in a single traversal.