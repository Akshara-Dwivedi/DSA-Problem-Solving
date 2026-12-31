# 1791. Find Center of Star Graph

**Difficulty:** Easy

**Topics:** Graph, Array

**Platform:** LeetCode

**Problem Link:** [https://leetcode.com/problems/find-center-of-star-graph/](https://leetcode.com/problems/find-center-of-star-graph/)

## Problem Statement

You are given an undirected star graph with `n` nodes and `n - 1` edges. A star graph has one center node connected to every other node.

Return the center node of the given star graph.

## Approach: Comparing the First Two Edges

- In a star graph, every edge contains the center node.
- Therefore, the first two edges must have one common node.
- Compare the first node of the first edge with both nodes of the second edge.
- If a match is found, return it; otherwise, return the second node of the first edge.

## Java Solution

See the implementation in [Solution.java](Solution.java).

## Complexity Analysis

- **Time Complexity:** O(1) – Only the first two edges are checked.
- **Space Complexity:** O(1) – No extra data structure is used.

## Key Takeaways

- A star graph has exactly one center node.
- The center node is common to every edge.
- Only the first two edges are sufficient to identify the center.

---

**Language:** Java  

**Author:** Akshara Dwivedi