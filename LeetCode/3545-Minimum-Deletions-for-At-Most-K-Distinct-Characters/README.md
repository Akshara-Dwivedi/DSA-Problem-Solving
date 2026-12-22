# LeetCode 3545: Minimum Deletions for At Most K Distinct Characters

**Difficulty:** Easy

**Topics:** Hash Table, String, Greedy, Sorting

**Platform:** LeetCode

**Problem Link:** https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/

## Problem Overview

Given a string `s` and an integer `k`, find the minimum number of deletions required so that the resulting string contains at most `k` distinct characters.

## Approach: Frequency Counting + Sorting

1. Create a frequency array of size 26 to count the occurrences of each lowercase English character.
2. Sort the frequency array in ascending order.
3. Delete all occurrences of the `26 - k` least frequent characters.
4. Add their frequencies to calculate the minimum number of deletions.

Removing the least frequent characters minimizes the total number of deletions.

## Java Solution

See [Solution.java](Solution.java).

## Complexity Analysis

**Time Complexity: O(n)**

Counting frequencies takes O(n), and sorting the fixed-size array of 26 elements takes constant time.

**Space Complexity: O(1)**

A fixed-size frequency array of 26 elements is used.

## Key Takeaways

- Frequency counting helps determine how often each character occurs.
- Greedy strategy: Remove the least frequent characters first.
- Sorting makes it easy to identify the characters with minimum frequencies.

---

**Language:** Java

**Author:** Akshara Dwivedi