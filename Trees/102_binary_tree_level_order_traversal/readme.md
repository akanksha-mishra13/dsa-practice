# 102. Binary Tree Level Order Traversal

## Problem
Given the root of a binary tree, return the values
of its nodes level by level from left to right.

## Approach: BFS using Queue

1. If the root is null, return an empty list.
2. Add the root node to a queue.
3. Store the current queue size to identify the level.
4. Remove each node belonging to that level.
5. Add its value to the current level list.
6. Insert its left and right children into the queue.
7. Add the completed level to the final result.
8. Repeat until the queue becomes empty.

## Key Concept
BFS processes nodes level by level.
The queue follows FIFO order.

## Complexity
Time Complexity: O(n)
Space Complexity: O(n)

n = number of nodes

## Topic
Trees, BFS, Queue, Level Order Traversal