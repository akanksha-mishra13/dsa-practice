# 733. Flood Fill

## Problem
Given an image, a starting pixel, and a new color,
change the starting pixel and all connected pixels
having the same original color.

## Approach: BFS

1. Store the original color of the starting pixel.
2. Add the starting pixel to a queue.
3. Change its color to the new color.
4. Explore its four neighboring pixels.
5. Add matching-color neighbors to the queue.
6. Continue until all connected pixels are changed.

## Key Concept
BFS explores all connected pixels level by level.

If the original color and new color are equal,
return immediately to avoid an infinite traversal.

## Complexity
Time Complexity: O(m * n)
Space Complexity: O(m * n)

## Topic
Queue, BFS, Grid Traversal