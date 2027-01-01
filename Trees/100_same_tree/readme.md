# 100. Same Tree

## Problem
Given the roots of two binary trees, determine whether they are structurally identical and have the same node values.

## Approach: Recursive DFS

1. If both nodes are null, return true.
2. If only one node is null, return false.
3. If their values differ, return false.
4. Compare their left subtrees recursively.
5. Compare their right subtrees recursively.
6. Both comparisons must be true.

## Key Concept
Two trees are identical only if their structure and corresponding node values are equal.

## Complexity
Time Complexity: O(n)
Space Complexity: O(h) recursion stack

n = number of nodes
h = height of tree

## Topic
Trees, DFS, Recursion, Tree Comparison