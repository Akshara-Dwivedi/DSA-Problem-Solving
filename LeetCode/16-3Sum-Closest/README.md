# 16. 3Sum Closest

**Difficulty:** Medium  
**Topics:** Array, Two Pointers, Sorting  
**Platform:** LeetCode  
**Problem Link:** [https://leetcode.com/problems/3sum-closest/](https://leetcode.com/problems/3sum-closest/)

## Problem Statement

Given an integer array `nums` and an integer `target`, find three integers at distinct indices whose sum is closest to the target.

Return the sum of these three integers.

Each input is guaranteed to have exactly one solution.

## Approach: Sorting + Two Pointers

1. Sort the input array using `Arrays.sort()`.
2. Initialize `max_diff` with `Integer.MAX_VALUE` to track the minimum difference found so far.
3. Initialize `result_sum` to store the closest sum.
4. Iterate through the array and fix one element using the `i` pointer.
5. Initialize two pointers:
   - `left = i + 1`
   - `right = n - 1`
6. Calculate the sum of the three elements and its absolute difference from the target.
7. If the current difference is smaller than `max_diff`, update `max_diff` and `result_sum`.
8. If the sum equals the target, return immediately because the exact target has been found.
9. Otherwise:
   - If the sum is less than the target, increment `left`.
   - If the sum is greater than the target, decrement `right`.
10. Return `result_sum` after checking all possible combinations.

## Java Solution

See [Solution.java](Solution.java).

## Complexity Analysis

- **Time Complexity:** O(n²) — Sorting takes O(n log n), followed by O(n²) for the two-pointer traversal.
- **Space Complexity:** O(1) auxiliary space, excluding the sorting implementation.

## Key Takeaways

- Sorting makes the Two Pointers approach possible.
- Two Pointers efficiently reduce the search space.
- Tracking the minimum absolute difference helps find the closest sum.
- An exact match allows early termination.
- This approach improves upon the brute-force O(n³) solution.

---

**Language:** Java  

**Author:** Akshara Dwivedi