# 102. Binary Tree Level Order Traversal

## Problem
Given the root of a binary tree, return its node values
level by level from left to right.

## Approach: Breadth-First Search (BFS)

- Insert the root into a queue.
- Process all nodes currently in the queue as one level.
- Add their children to the queue.
- Repeat until the queue becomes empty.

## Complexity
- Time Complexity: O(n)
- Space Complexity: O(n)

## Key Concept
A queue processes tree nodes in FIFO order,
which naturally supports level-by-level traversal.
