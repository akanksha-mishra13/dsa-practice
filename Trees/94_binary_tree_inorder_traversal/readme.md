# 94. Binary Tree Inorder Traversal

## Problem
Given the root of a binary tree, return the inorder
traversal of its nodes.

## Approach: Recursive DFS

Inorder follows the order:
Left → Root → Right

1. Check whether the current node is null.
2. Recursively traverse the left subtree.
3. Add the current node's value to the result.
4. Recursively traverse the right subtree.

## Key Concept
Inorder traversal of a Binary Search Tree produces
values in sorted ascending order.

## Complexity
Time Complexity: O(n)
Space Complexity: O(h) recursion stack

n = number of nodes
h = height of tree

## Topic
Trees, DFS, Inorder Traversal, Recursion