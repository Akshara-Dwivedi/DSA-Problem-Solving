# 15. 3Sum

**Difficulty:** Medium  
**Topics:** Array, Two Pointers, Sorting  
**Platform:** LeetCode  
**Problem Link:** [15. 3Sum](https://leetcode.com/problems/3sum/)

## Problem Overview

Given an integer array `nums`, find all unique triplets `[nums[i], nums[j], nums[k]]` such that:

- The indices `i`, `j`, and `k` are distinct.
- The sum of the three elements is equal to `0`.
- The result must not contain duplicate triplets.

Return all valid triplets.

## Approach: Sorting + Two Pointers

1. Sort the input array using `Arrays.sort()`.
2. Iterate through the array and fix one element using the `i` pointer.
3. Skip duplicate elements at the `i` position to avoid duplicate triplets.
4. If `nums[i] > 0`, stop the loop because the remaining elements are also positive.
5. Initialize two pointers:
   - `left = i + 1`
   - `right = nums.length - 1`
6. Calculate the sum of the three elements.
   - If the sum is `0`, add the triplet to the result.
   - If the sum is less than `0`, increment `left` to increase the sum.
   - If the sum is greater than `0`, decrement `right` to decrease the sum.
7. After finding a valid triplet, skip duplicate values at both pointers.
8. Continue until all possible unique triplets have been considered.

The `long` data type is used for calculating the sum to avoid potential integer overflow.

## Java Solution

See [Solution.java](Solution.java).

## Complexity Analysis

- **Time Complexity:** O(n²) — Sorting takes O(n log n), followed by O(n²) for the two-pointer traversal.
- **Space Complexity:** O(1) auxiliary space, excluding the output list and the internal sorting implementation.

## Key Takeaways

- Sorting makes the Two Pointers approach possible.
- Two Pointers help reduce the time complexity from O(n³) to O(n²).
- Skipping duplicate elements ensures unique triplets.
- Early termination when the fixed element becomes positive improves efficiency.
- Using `long` helps prevent integer overflow during sum calculation.

---

**Language:** Java  
**Author:** Akshara Dwivedi