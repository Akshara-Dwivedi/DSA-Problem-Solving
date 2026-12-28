# 3964. Minimum Lights to Illuminate a Road

**Difficulty:** Medium  
**Topics:** Array, Greedy, Difference Array, Prefix Sum  
**Platform:** LeetCode  
**Problem Link:** [https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/](https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/)

## Problem Statement

You are given an integer array `lights` representing positions on a road.

- If `lights[i] > 0`, a working bulb at position `i` illuminates the range from `max(0, i - lights[i])` to `min(n - 1, i + lights[i])`.
- If `lights[i] == 0`, there is no working bulb at that position.
- An additional bulb can be installed at any position and illuminates the position itself and its immediate neighbors.

Return the minimum number of additional bulbs required to illuminate every position.

## Approach: Difference Array + Greedy

1. Create a difference array of size `n + 3` to track the coverage of existing bulbs.
2. Traverse the `lights` array.
3. For every working bulb (`lights[i] > 0`):
   - Calculate its left boundary using `Math.max(0, i - lights[i])`.
   - Calculate its right boundary using `Math.min(n - 1, i + lights[i])`.
   - Update the difference array using `diff[l]++` and `diff[r + 1]--`.
4. Traverse the road while maintaining a running sum of the difference array.
5. If `sum == 0`, the current position is not illuminated:
   - Install an additional bulb using the greedy strategy.
   - Increment the result.
   - Update `sum` and `diff[i + 3]` to mark the coverage of the additional bulb.
6. Return the total number of additional bulbs required.

The greedy strategy handles the first uncovered position by placing an additional bulb as far right as possible while still covering that position, allowing it to illuminate the next two positions as well.

## Java Solution

See [Solution.java](Solution.java).

## Complexity Analysis

- **Time Complexity:** O(n) — One traversal to process existing bulbs and another to calculate coverage and install additional bulbs.
- **Space Complexity:** O(n) — The difference array requires O(n) extra space.

## Key Takeaways

- Difference Arrays efficiently handle multiple range updates.
- Prefix sums help determine whether a position is currently illuminated.
- Greedy strategies help minimize the number of additional bulbs.
- Combining Difference Arrays with Greedy techniques can solve range-coverage problems efficiently.

---

**Language:** Java  

**Author:** Akshara Dwivedi