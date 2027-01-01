# 110. Balanced Binary Tree

## Problem
Determine whether a binary tree is height-balanced.

A tree is balanced if the height difference between
the left and right subtrees of every node is at most 1.

## Approach: Bottom-Up DFS

1. Calculate the height of the left subtree.
2. If it is unbalanced, return -1 immediately.
3. Calculate the height of the right subtree.
4. If it is unbalanced, return -1 immediately.
5. Check whether the height difference exceeds 1.
6. If balanced, return the current height.

## Key Concept
Use -1 as a signal that a subtree is unbalanced.

This avoids repeatedly calculating subtree heights.

## Complexity
Time Complexity: O(n)
Space Complexity: O(h)

n = number of nodes
h = height of tree

## Topic
Trees, DFS, Recursion, Balanced Binary Tree