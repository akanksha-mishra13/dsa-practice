# 236. Lowest Common Ancestor of a Binary Tree

## Problem
Given a binary tree and two nodes p and q,
find their lowest common ancestor (LCA).

The LCA is the lowest node in the tree
that has both p and q as descendants.
A node can be a descendant of itself.

## Approach: Recursive DFS

1. If the root is null, return null.
2. If the root matches p or q, return the root.
3. Search for p and q in the left subtree.
4. Search for p and q in the right subtree.
5. If both searches return non-null nodes,
   the current root is their LCA.
6. Otherwise, return the non-null result.

## Key Concept
If p and q are found in different subtrees,
their lowest common ancestor is the current node.

## Complexity
Time Complexity: O(n)
Space Complexity: O(h) recursion stack

n = number of nodes
h = height of tree

## Topic
Trees, DFS, Recursion, Lowest Common Ancestor