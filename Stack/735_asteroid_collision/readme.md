# 735. Asteroid Collision

## Problem
Given an array of asteroids moving in a line:
- Positive values move right.
- Negative values move left.
- Absolute value represents asteroid size.

When two asteroids collide, the smaller one explodes.
If both have equal size, both explode.

Return the remaining asteroids.

## Approach: Stack Simulation

- Traverse the asteroid array.
- A collision is possible when the stack top is positive
  and the current asteroid is negative.
- Compare their absolute sizes.
- Remove the smaller asteroid.
- If sizes are equal, remove both.
- Push the current asteroid if it survives.

## Complexity
- Time Complexity: O(n)
- Space Complexity: O(n)

## Key Concept
A stack keeps track of surviving asteroids.
Each asteroid is pushed and popped at most once.