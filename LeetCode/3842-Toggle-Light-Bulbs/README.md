# 3842. Toggle Light Bulbs

**Platform:** LeetCode  
**Topics:** Array, Simulation  
**Language:** Java

## Approach: Boolean Array

- Create a boolean array of size 101 to track the state of each bulb.
- Initially, all bulbs are OFF (`false`).
- Traverse the input list and toggle the corresponding bulb using `!`.
- Traverse the boolean array from index 1 to 100 and add every bulb that is ON to the result list.
- Since we traverse in ascending order, the result is automatically sorted.

## Complexity Analysis

- **Time Complexity:** O(n + 100), where n is the size of the input list. Effectively O(n).
- **Auxiliary Space Complexity:** O(1), because the boolean array has a fixed size of 101 (excluding the output list).