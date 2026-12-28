# 112. Path Sum

## Problem
Given the root of a binary tree and an integer targetSum, determine whether the tree has a root-to-leaf path whose node values add up to targetSum.

## Approach: Recursive DFS

1. If the root is null, return false.
2. If the current node is a leaf, check whether its value equals the remaining sum.
3. Subtract the current node's value from the target.
4. Recursively search the left subtree.
5. Recursively search the right subtree.
6. Return true if either subtree contains a valid path.

## Key Concept
A root-to-leaf path is valid only when the sum includes every node from the root through a leaf.

## Complexity
Time Complexity: O(n)
Space Complexity: O(h) recursion stack

n = number of nodes
h = height of tree

## Topic
Trees, DFS, Recursion, Path Sum