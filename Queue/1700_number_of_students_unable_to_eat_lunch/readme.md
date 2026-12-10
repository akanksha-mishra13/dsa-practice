# 1700. Number of Students Unable to Eat Lunch

## Problem
Students stand in a queue and sandwiches are arranged
in a stack. Students take their preferred sandwich.
Find how many students cannot eat.

## Approach: Frequency Counting

- Count students who prefer each sandwich type.
- Traverse sandwiches in their given order.
- If nobody prefers the current sandwich, stop.
- Otherwise, decrease the corresponding count.

## Complexity
- Time Complexity: O(n)
- Space Complexity: O(1)

## Key Concept
Frequency counting avoids repeatedly rotating the queue.