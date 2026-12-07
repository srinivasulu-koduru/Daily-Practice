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
**Runtime:** 1 ms (beats 93.67%)  
**Memory:** 47.1 MB (beats 81.59%)  
**Submitted:** 2026-12-07T10:26:07.244Z  

```java
class Solution {
    public int trap(int[] height) {
       int left=0;
       int right=height.length-1;
       int l_h=height[left];
       int r_h=height[right];
       int s_w=0;
       while(left<right)
       {
        if(l_h<r_h)
        {
         left++;
         l_h=Math.max(l_h,height[left]);
         s_w+=l_h-height[left];
         
        }
        else
        {
            right--;
         r_h=Math.max(r_h,height[right]);
         s_w+=r_h-height[right];
        
        }
       }
       return s_w ;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/trapping-rain-water/)