# 200. Number of Islands

## Problem
Given a 2D grid containing land ('1') and water ('0'),
count the number of islands.

An island consists of connected land cells.
Only horizontal and vertical connections are allowed.

## Approach: BFS

1. Traverse every cell in the grid.
2. If a cell contains land, increment the island count.
3. Start BFS from that cell.
4. Visit all connected land cells.
5. Mark visited cells as water to avoid revisiting.
6. Continue until the entire grid is processed.

## Key Concept
Every BFS traversal discovers one complete island.

## Complexity
Time Complexity: O(m * n)
Space Complexity: O(m * n)

## Topic
Queue, BFS, Grid Traversal