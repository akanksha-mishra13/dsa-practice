# 752. Open the Lock

## Problem
A lock contains four rotating digits, initially set to 0000.

Each move rotates one digit forward or backward.
Some combinations are forbidden.

Find the minimum number of moves required
to reach the target combination.

## Approach: BFS

1. Store forbidden combinations in a HashSet.
2. Start BFS from 0000.
3. Generate two new combinations for each digit:
   one by rotating forward and one backward.
4. Ignore forbidden or already visited combinations.
5. Add valid combinations to the queue.
6. Return the number of moves when the target is reached.
7. Return -1 if the target is unreachable.

## Key Concept
Each lock combination is a state.
BFS finds the minimum number of moves to reach
the target state.

## Complexity
Time Complexity: O(10^4)
Space Complexity: O(10^4)

## Topic
Queue, BFS, State Space Search, HashSet