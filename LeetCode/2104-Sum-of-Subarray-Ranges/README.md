# LeetCode 2104: Sum of Subarray Ranges

**Difficulty:** Medium

**Topics:** Array, Stack, Monotonic Stack

**Platform:** LeetCode

**Problem Link:** https://leetcode.com/problems/sum-of-subarray-ranges/

## Problem Overview

Given an integer array `nums`, calculate the sum of the ranges of all non-empty subarrays.

The range of a subarray is:

`Maximum Element - Minimum Element`

## Approach: Monotonic Stack

Instead of calculating the range of every subarray individually, we calculate:

**Answer = Sum of Subarray Maximums - Sum of Subarray Minimums**

For each element, we determine how many subarrays consider it the maximum or minimum.

### 1. Sum of Subarray Minimums

For every element, find:

- Previous Smaller Element (PSE)
- Next Smaller Element (NSE)

The number of subarrays in which `nums[i]` is the minimum:

`(i - PSE) * (NSE - i)`

Its contribution is:

`nums[i] * left * right`

### 2. Sum of Subarray Maximums

Similarly, find:

- Previous Greater Element (PGE)
- Next Greater Element (NGE)

The number of subarrays in which `nums[i]` is the maximum:

`(i - PGE) * (NGE - i)`

Its contribution is:

`nums[i] * left * right`

### 3. Final Answer

Subtract the sum of minimums from the sum of maximums.

**Important:** The stack comparisons use different strict/non-strict conditions to handle duplicate elements without counting the same subarray multiple times.

## Java Solution

See [Solution.java](Solution.java).

## Complexity Analysis

**Time Complexity: O(n)**

Each element is pushed into and popped from the monotonic stacks at most once. All four stack traversals take linear time.

**Space Complexity: O(n)**

Four result arrays and stack arrays require linear auxiliary space.

## Key Takeaways

- Use monotonic stacks to find previous and next smaller/greater elements.
- Contribution technique helps calculate how many subarrays contain an element as their minimum or maximum.
- Handle duplicate elements carefully using strict and non-strict comparisons.
- Use `long` to avoid integer overflow while calculating contributions.

---

**Language:** Java

**Author:** Akshara Dwivedi