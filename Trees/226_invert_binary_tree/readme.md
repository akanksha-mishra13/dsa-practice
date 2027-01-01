# 226. Invert Binary Tree

## Problem
Given the root of a binary tree, invert the tree
by swapping its left and right children at every node.

## Approach: Recursive DFS

1. If the root is null, return null.
2. Swap the left and right children.
3. Recursively invert the left subtree.
4. Recursively invert the right subtree.
5. Return the root.

## Key Concept
Inverting a binary tree means creating its mirror image
by swapping the children of every node.

## Complexity
Time Complexity: O(n)
Space Complexity: O(h) recursion stack

n = number of nodes
h = height of tree

## Topic
Trees, DFS, Recursion, Tree Transformation