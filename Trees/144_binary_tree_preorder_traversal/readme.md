# 144. Binary Tree Preorder Traversal

## Problem
Given the root of a binary tree, return the preorder
traversal of its nodes.

## Approach: Recursive DFS

Preorder follows the order:
Root → Left → Right

1. Check whether the current node is null.
2. Add the current node's value to the result.
3. Recursively traverse the left subtree.
4. Recursively traverse the right subtree.

## Key Concept
In preorder, the root is processed before its children.

## Complexity
Time Complexity: O(n)
Space Complexity: O(h) recursion stack

n = number of nodes
h = height of tree

## Topic
Trees, DFS, Preorder Traversal, Recursion
