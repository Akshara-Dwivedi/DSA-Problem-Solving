# LeetCode 977: Squares of a Sorted Array

**Difficulty:** Easy

**Topics:** Array, Two Pointers, Sorting

**Platform:** LeetCode

**Problem Link:** https://leetcode.com/problems/squares-of-a-sorted-array/

## Problem Overview

Given an integer array `nums` sorted in non-decreasing order, return an array containing the squares of all elements, also sorted in non-decreasing order.

## Approach: Two Pointers

1. Initialize `i = 0` at the beginning and `j = n - 1` at the end of the array.
2. Initialize `k = n - 1` to fill the result array from right to left.
3. Calculate the squares of `nums[i]` and `nums[j]`.
4. Compare both squares and place the larger one at `result[k]`.
5. Move the corresponding pointer inward and decrement `k`.
6. Repeat until the result array is completely filled.

Since the original array is sorted, the largest square must come from either end of the array.

## Java Solution

See [Solution.java](Solution.java).

## Complexity Analysis

**Time Complexity: O(n)**

Each element is processed exactly once using two pointers.

**Space Complexity: O(n)**

An additional result array of size `n` is used.

## Key Takeaways

- Two Pointers can optimize problems involving sorted arrays.
- Compare squares from both ends instead of sorting the squared array.
- Fill the result array from right to left to maintain sorted order.

---

**Language:** Java

**Author:** Akshara Dwivedi