# 145. Binary Tree Postorder Traversal

## Problem
Given the root of a binary tree, return the postorder
traversal of its nodes.

## Approach: Recursive DFS

Postorder follows the order:
Left → Right → Root

1. Check whether the current node is null.
2. Recursively traverse the left subtree.
3. Recursively traverse the right subtree.
4. Add the current node's value to the result.

## Key Concept
In postorder, the root is processed after both subtrees.

It is useful in tree deletion and subtree processing.

## Complexity
Time Complexity: O(n)
Space Complexity: O(h) recursion stack

n = number of nodes
h = height of tree

## Topic
Trees, DFS, Postorder Traversal, Recursion