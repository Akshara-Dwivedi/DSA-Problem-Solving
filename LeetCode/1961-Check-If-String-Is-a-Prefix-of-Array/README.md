# LeetCode 1961: Check If String Is a Prefix of Array

**Difficulty:** Easy

**Topics:** Array, String

**Platform:** LeetCode

**Problem Link:** https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/

## Problem Overview

Given a string `s` and an array of strings `words`, determine whether `s` can be formed by concatenating the first `k` strings of `words`, where `k` must be positive.

Return `true` if it is possible; otherwise, return `false`.

## Approach: Character-by-Character Comparison

We iterate through the words array and compare each character of every word with the corresponding character in string `s`.

1. Initialize a pointer `i = 0` to track the current position in `s`.
2. Traverse each word in the `words` array.
3. Compare every character of the current word with `s.charAt(i)`.
4. If the characters match, increment `i`.
5. If the characters do not match or `s` has no more characters, return `false`.
6. After processing each word, check whether `i == s.length()`. If true, return `true`.

If all words are processed without forming the complete string, return `false`.

## Java Solution

See [Solution.java](Solution.java).

## Complexity Analysis

**Time Complexity: O(n)**

Where `n` is the length of string `s`. Each character is compared at most once before the algorithm returns.

**Space Complexity: O(1)**

Only a few variables are used. No additional data structures are required.

## Key Takeaway

Character-by-character comparison is useful when checking whether one string can be formed from consecutive parts of another sequence. We can solve this problem efficiently without creating an additional concatenated string.

---

**Language:** Java

**Author:** Akshara Dwivedi