# 1091. Shortest Path in Binary Matrix

## Problem
Find the shortest clear path from the top-left cell
to the bottom-right cell of a binary matrix.

Movement is allowed in eight directions.
A cell containing 0 is clear.
A cell containing 1 is blocked.

## Approach: BFS

1. Check whether the starting and ending cells are blocked.
2. Add the starting cell to the queue with distance 1.
3. Explore all eight neighboring cells.
4. Visit only clear cells.
5. Mark visited cells to avoid repeated exploration.
6. Return the distance when the destination is reached.
7. Return -1 if no path exists.

## Key Concept
BFS finds the shortest path in an unweighted graph.

## Complexity
Time Complexity: O(n * n)
Space Complexity: O(n * n)

## Topic
Queue, BFS, Shortest Path, Grid Traversal