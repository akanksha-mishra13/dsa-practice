# 649. Dota2 Senate

## Problem
Radiant and Dire senators take turns banning members
of the opposing party. Determine which party wins.

## Approach: Two Queues

- Store the indices of Radiant and Dire senators.
- Compare the front indices of both queues.
- The senator with the smaller index acts first.
- The acting senator bans the opponent.
- Add the acting senator's index plus n to its queue
  to represent their next turn in the following round.
- Continue until one queue becomes empty.

## Complexity
- Time Complexity: O(n)
- Space Complexity: O(n)

## Key Concept
Queues simulate the order of turns in repeated rounds.