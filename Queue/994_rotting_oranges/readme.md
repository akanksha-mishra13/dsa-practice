# 994. Rotting Oranges

## Problem
A grid contains fresh oranges, rotten oranges, and empty cells.
Every minute, rotten oranges infect adjacent fresh oranges.

Return the minimum minutes required to rot all oranges.
Return -1 if some fresh oranges cannot become rotten.

## Approach: Multi-source BFS

- Insert all initially rotten oranges into a queue.
- Count all fresh oranges.
- Process the queue level by level.
- Each level represents one minute.
- Rot fresh neighboring oranges and add them to the queue.
- Stop when no fresh oranges remain or the queue is empty.

## Complexity
- Time Complexity: O(m × n)
- Space Complexity: O(m × n)

## Key Concept
Multi-source BFS explores simultaneously from all
initially rotten oranges.