# 856. Score of Parentheses

## Problem
Calculate the score of a balanced parentheses string.

Rules:
- () has score 1.
- AB has score A + B.
- (A) has score 2 * A.

## Approach: Stack

- Push 0 when an opening parenthesis appears.
- When a closing parenthesis appears:
  - Pop the inner score.
  - Calculate max(2 * inner score, 1).
  - Add it to the enclosing score.
- Return the final score.

## Complexity
- Time Complexity: O(n)
- Space Complexity: O(n)

## Key Concept
A stack stores scores at different nesting levels
and makes nested expression evaluation possible.