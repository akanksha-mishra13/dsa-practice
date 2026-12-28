# 101. Symmetric Tree

## Problem
Given the root of a binary tree, determine whether it is symmetric around its center.

## Approach: Recursive Mirror Comparison

1. Compare the left and right subtrees.
2. If both nodes are null, they are equal.
3. If only one node is null, they are not symmetric.
4. Check whether both node values are equal.
5. Compare the outer children.
6. Compare the inner children.
7. Both comparisons must be true.

## Key Concept
A symmetric tree is a mirror image of itself.

Mirror comparison:
Left.left = Right.right
Left.right = Right.left

## Complexity
Time Complexity: O(n)
Space Complexity: O(h) recursion stack

n = number of nodes
h = height of tree

## Topic
Trees, DFS, Recursion, Symmetry