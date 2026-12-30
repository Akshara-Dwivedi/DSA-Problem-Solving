# 2053. Kth Distinct String in an Array

**Difficulty:** Easy  
**Topics:** Array, Hash Table, String, Counting  
**Platform:** LeetCode  
**Problem Link:** [https://leetcode.com/problems/kth-distinct-string-in-an-array/](https://leetcode.com/problems/kth-distinct-string-in-an-array/)

## Problem Statement

Given an array of strings `arr` and an integer `k`, return the kth distinct string in the array.

A distinct string is a string that appears exactly once in the array.

- Strings must be considered in their original order.
- If fewer than `k` distinct strings exist, return an empty string `""`.

## Approach: HashMap + Frequency Counting

1. Create a `HashMap<String, Integer>` to store the frequency of each string.
2. Traverse the array and count the occurrences of every string using `getOrDefault()`.
3. Traverse the array again in its original order.
4. Check whether the frequency of the current string is `1`.
5. If the string is distinct, decrement `k`.
6. When `k` becomes `0`, return the current string.
7. If no kth distinct string is found, return an empty string `""`.

Using a HashMap allows efficient frequency counting while the second traversal preserves the original order of the strings.

## Java Solution

See [Solution.java](Solution.java).

## Complexity Analysis

- **Time Complexity:** O(n) — Two traversals of the array with O(1) average-time HashMap operations.
- **Space Complexity:** O(n) — The HashMap stores the frequencies of distinct strings.

## Key Takeaways

- HashMaps are useful for counting the frequency of elements.
- `getOrDefault()` simplifies frequency counting.
- A second traversal helps maintain the original order of elements.
- Decrementing `k` helps identify the kth distinct string without sorting.

---

**Language:** Java  

**Author:** Akshara Dwivedi