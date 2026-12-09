# Trapping Rain Water

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given `n` non-negative integers representing an elevation map where the width of each bar is `1`, compute how much water it can trap after raining.

 

Original
Java
 **Example 1:** 

```
Input: height = [0,1,0,2,1,0,1,3,2,1,2,1]
Output: 6
Explanation: The above elevation map (black section) is represented by array [0,1,0,2,1,0,1,3,2,1,2,1]. In this case, 6 units of rain water (blue section) are being trapped.

```

 **Example 2:** 

```
Input: height = [4,2,0,3,2,5]
Output: 9

```

 

 **Constraints:** 

- n == height.length
- 1 <= n <= 2 * 104
- 0 <= height[i] <= 105

## Solution

**Language:** Java  
**Runtime:** 0 ms  
**Memory:** 41.9 MB  
**Submitted:** 2026-12-09T15:46:09.687Z  

```java
class Solution {
    public int trap(int[] height) {
      int left=0;
      int right=height.length-1;
      int left_max=0;
      int right_max=0;
      int water=0;
      while(left<right)
      {
          
                 left_max=Math.max(left_max,height[left]);
                 water+=left_max-height[left];
                 left++;
          
         
      }
      return water;

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/trapping-rain-water/)