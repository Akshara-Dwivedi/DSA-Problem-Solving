# 3842. Toggle Light Bulbs

**Difficulty:** Easy  
**Topics:** Array, Simulation  
**Platform:** LeetCode  
**Problem Link:** [3842. Toggle Light Bulbs](https://leetcode.com/problems/toggle-light-bulbs/)

## Problem Overview

You are given a list of integers representing light bulbs numbered from 1 to 100. Initially, all bulbs are OFF.

For each number in the list:
- If the corresponding bulb is OFF, turn it ON.
- If the corresponding bulb is ON, turn it OFF.

Return the list of bulbs that remain ON in ascending order.

## Approach: Boolean Array (Simulation)

1. Create a boolean array of size 101 to store the state of each bulb.
2. Initially, all elements are `false`, representing bulbs that are OFF.
3. Traverse the input list and toggle the state of each corresponding bulb using the NOT (`!`) operator.
4. Traverse the boolean array from index 1 to 100.
5. Add the indices of all bulbs that are ON to the result list.

Since we traverse the array in ascending order, the resulting list is automatically sorted.

## Java Solution

See [Solution.java](Solution.java).

## Complexity Analysis

- **Time Complexity:** O(n + 100), effectively O(n).
- **Space Complexity:** O(1) auxiliary space because the boolean array has a fixed size of 101, excluding the output list.

## Key Takeaways

- Boolean arrays can efficiently track the state of objects.
- The NOT (`!`) operator is useful for toggling between `true` and `false`.
- Traversing an array in ascending order produces sorted output without an additional sorting operation.

---

**Language:** Java  
**Author:** Akshara Dwivedi