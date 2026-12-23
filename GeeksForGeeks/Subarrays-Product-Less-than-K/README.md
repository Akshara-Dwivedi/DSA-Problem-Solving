# GFG: Subarrays Product Less than K

**Platform:** GeeksforGeeks

**Topics:** Array, Sliding Window, Two Pointers

## Problem Overview

Given an array of positive integers and an integer `k`, count the number of contiguous subarrays whose product is strictly less than `k`.

## Approach: Sliding Window (Two Pointers)

1. Initialize two pointers `left = 0` and `right = 0`, and set `product = 1`.
2. Expand the window by multiplying `arr[right]` into the product.
3. If `product >= k`, shrink the window from the left by dividing out elements until the product becomes less than `k`.
4. Add `right - left + 1` to the count because all subarrays ending at `right` within the current window are valid.
5. Return the total count.

**Edge Case:** If `k <= 1`, return `0` because all array elements are positive.

## Java Solution

See [Solution.java](Solution.java).

## Complexity Analysis

**Time Complexity: O(n)**

Each element is added to and removed from the sliding window at most once.

**Space Complexity: O(1)**

Only a few variables are used.

## Key Takeaways

- Sliding Window is useful for contiguous subarray problems.
- Two pointers help maintain a valid window efficiently.
- `right - left + 1` counts all valid subarrays ending at the current right pointer.
- Since all elements are positive, shrinking the window reduces the product.

---

**Language:** Java

**Author:** Akshara Dwivedi