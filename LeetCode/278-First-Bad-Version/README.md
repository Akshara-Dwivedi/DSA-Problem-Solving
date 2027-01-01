# 278. First Bad Version

**Difficulty:** Easy

**Topics:** Binary Search, Interactive

**Platform:** LeetCode

**Problem Link:** [https://leetcode.com/problems/first-bad-version/](https://leetcode.com/problems/first-bad-version/)

## Problem Statement

You are given `n` versions numbered from `1` to `n`. Once a version becomes bad, all subsequent versions are also bad.

You are provided with an API `isBadVersion(version)` that checks whether a version is bad.

Find and return the first bad version while minimizing the number of API calls.

## Approach: Binary Search

- Initialize `left = 1` and `right = n`.
- Calculate the middle version using `left + (right - left) / 2` to avoid integer overflow.
- If `isBadVersion(mid)` returns `true`, the first bad version lies at `mid` or before it. Update `right = mid`.
- Otherwise, the first bad version lies after `mid`. Update `left = mid + 1`.
- Continue until `left == right`.
- Return `left` as the first bad version.

## Java Solution

See the implementation in [Solution.java](Solution.java).

## Complexity Analysis

- **Time Complexity:** O(log n) – Binary search reduces the search space by half in each iteration.
- **Space Complexity:** O(1) – Only a constant amount of extra space is used.

## Key Takeaways

- Binary Search is useful when searching in a sorted or monotonic search space.
- The first bad version can be found efficiently because all versions after it are also bad.
- Using `left + (right - left) / 2` helps avoid integer overflow.

---

**Language:** Java  

**Author:** Akshara Dwivedi