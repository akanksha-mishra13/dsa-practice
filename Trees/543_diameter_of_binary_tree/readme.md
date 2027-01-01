# 543. Diameter of Binary Tree

## Problem
Find the diameter of a binary tree.

The diameter is the length of the longest path
between any two nodes.

The path may or may not pass through the root.

## Approach: DFS

1. Calculate the height of the left subtree.
2. Calculate the height of the right subtree.
3. The diameter passing through the current node is
   left height + right height.
4. Update the maximum diameter.
5. Return the current node's height.

## Key Concept
At every node, calculate the longest path passing
through that node using its left and right heights.

## Complexity
Time Complexity: O(n)
Space Complexity: O(h)

n = number of nodes
h = height of tree

## Topic
Trees, DFS, Recursion, Diameter