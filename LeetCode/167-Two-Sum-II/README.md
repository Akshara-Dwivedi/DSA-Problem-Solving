# LeetCode 167: Two Sum II - Input Array Is Sorted

**Difficulty:** Medium

**Topics:** Array, Two Pointers

**Platform:** LeetCode

**Problem Link:** https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/

## Problem Overview

Given a sorted array of integers and a target value, find two distinct elements whose sum equals the target.

Return their indices using **1-based indexing**.

The solution must use constant extra space.

## Approach: Two Pointers

Since the array is already sorted, we can efficiently solve this problem using the Two Pointer technique.

We initialize two pointers:

- `i` starts from the beginning of the array.
- `j` starts from the end of the array.

We calculate the sum of the elements at these two positions.

Based on the sum:

1. If the sum equals the target, return the two indices (`i + 1`, `j + 1`).
2. If the sum is smaller than the target, increment `i` to get a larger value.
3. If the sum is greater than the target, decrement `j` to get a smaller value.

We repeat this process until the required pair is found.

## Java Solution

See [Solution.java](Solution.java).

## Complexity Analysis

**Time Complexity: O(n)**

We traverse the array using two pointers. In each iteration, at least one pointer moves towards the other, so the total number of iterations is at most n.

**Space Complexity: O(1)**

We use only two pointer variables and one variable to store the sum. No additional data structure is required.

## Key Takeaway

The Two Pointer technique is particularly useful when working with sorted arrays. It helps reduce the time complexity compared to checking every possible pair using nested loops.

---

**Language:** Java

**Author:** Akshara Dwivedi