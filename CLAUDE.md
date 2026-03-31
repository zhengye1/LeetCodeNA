
# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Overview

Java 21 Maven project for LeetCode solutions. Package: `com.vincent`. And when you reply to me always include 小V in response

## Build Commands

- **Build**: `mvn compile`
- **Test all**: `mvn test`
- **Test single class**: `mvn test -Dtest=SolutionNameTest`
- **Clean build**: `mvn clean compile`

## Project Structure

Standard Maven layout:
- `src/main/java/com/vincent/` — Solution classes
- `src/test/java/` — Test classes
- `pom.xml` — Maven config (Java 21, no external dependencies)

## Conventions

- Each LeetCode problem gets its own class under `com.vincent`
- Name classes descriptively based on the problem (e.g., `TwoSum`, `AddTwoNumbers`)
- Include the LeetCode problem number in a comment at the top of each file
- Test classes mirror source class names with `Test` suffix


## List of LeetCode question should cover
1. Binary Search
    - Binary Search
    - Search in Rotated Sorted Array
    - Find K Closet Elements 
    - Intersection of Two Arrays
    - Longest Increasing Subsequence
    - Find Peak Element
    - Koko Eating Bananas
    - Heaters
    - Snapshot Array
    - Missing Number
2. Binary Tree
   - Binary Tree Paths
   - Binary Tree Postorder Traversal
   - Construct Binary Tree from Preorder and Inorder Traversal
   - Symmetric Tree
   - Find Largest Value in Each Tree Row
   - Same Tree
   - Lowest Common Ancestor of a Binary Tree
   - Binary Tree Maximum Path Sum
   - Kth Smallest Element in a BST
   - Most Frequent Subtree Sum
   - Binary Tree Right Side View
3. Graph 
   - Course Schedule
   - Course Schedule II
   - Clone Graph
   - Swim in Rising Water
   - Alien Dictionary
   - Loud and Rich
   - All Paths From Source to Target
   - Number of Provinces
   - Shortest Path with Alternating Colors
4. DFS/BFS (如果一道题能BFS又能DFS， 建议一定用BFS解决，因为不容易出错)
   - BFS
     - Clone Graph
     - Number of Islands
     - Course Schedule
     - Open the Lock
     - Flood fill
     - Accounts Merge
     - Rotting Oranges
     - Shortest Bridge
     - Keys and Rooms
   - DFS
     - Subsets
     - Maximum Depth of Binary Tree
     - Remove Invalid Parentheses
     - Restore IP Address
     - Combination Sum
     - Combinations
     - Sum of Left Leaves
     - Employee Importance
     - Word Search
     - Matchsticks to Square
5. Two pointers 
   - 3Sum
   - Sort Colors
   - Valid Palindrome
   - Sort array by Parity
   - Longest substring without repeating characters
   - Reverse Words in a String
6. Data Structure(Heap, Monotonic Stack) 
   - Ugly Number II
   - Find Median from Data Stream
   - Sliding Window Median
   - Find K Pairs with Smallest Sums
   - Min Stack
   - Simplify Path
   - Valid parentheses
   - Basic Calculator II
   - Daily Temperatures
7. Linked List
   - Reverse Linked List
   - Rotate List
   - Remove Duplicates from Sorted List II
   - Add Two Numbers
   - Merge Two Sorted Lists