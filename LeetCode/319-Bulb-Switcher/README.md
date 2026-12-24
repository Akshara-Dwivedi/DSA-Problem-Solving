# LeetCode 319: Bulb Switcher

**Difficulty:** Medium

**Topics:** Math, Brainteaser

**Platform:** LeetCode

**Problem Link:** https://leetcode.com/problems/bulb-switcher/

## Problem Overview

Given `n` bulbs initially turned off, toggle bulbs in successive rounds. In round `i`, toggle every `i-th` bulb.

Return the number of bulbs that remain ON after all `n` rounds.

## Approach: Mathematical (Perfect Squares)

- Each bulb is toggled once for every divisor of its position.
- Divisors normally occur in pairs, so most bulbs are toggled an even number of times and remain OFF.
- Perfect squares have an odd number of divisors because their square root is counted only once.
- Therefore, only bulbs at perfect-square positions remain ON.

The number of perfect squares from `1` to `n` is:

`floor(√n)`

## Java Solution

See [Solution.java](Solution.java).

## Complexity Analysis

**Time Complexity: O(1)**

The solution uses a single square root calculation.

**Space Complexity: O(1)**

Only a constant amount of extra space is used.

## Key Takeaways

- A bulb remains ON only if its position has an odd number of divisors.
- Only perfect squares have an odd number of divisors.
- Mathematical observations can replace unnecessary simulation.

---

**Language:** Java

**Author:** Akshara Dwivedi