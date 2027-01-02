# 98. Validate Binary Search Tree

## Problem
Given the root of a binary tree, determine whether
it is a valid Binary Search Tree.

## Approach: Recursive Range Validation

1. Start with the range Long.MIN_VALUE to Long.MAX_VALUE.
2. Check whether the current node lies inside its range.
3. For the left subtree, update the maximum to the current value.
4. For the right subtree, update the minimum to the current value.
5. If any node violates its allowed range, return false.
6. Otherwise, return true.

## Key Concept
Every node must satisfy the BST property
with respect to all its ancestors, not just its parent.

Use long boundaries to handle Integer.MIN_VALUE
and Integer.MAX_VALUE safely.

## Complexity
Time Complexity: O(n)
Space Complexity: O(h) recursion stack

n = number of nodes
h = height of tree

## Topic
Trees, BST, DFS, Recursion, Validation