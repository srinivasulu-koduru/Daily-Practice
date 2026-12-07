# Container With Most Water

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `height` of length `n`. There are `n` vertical lines drawn such that the two endpoints of the `ith` line are `(i, 0)` and `(i, height[i])`.

Find two lines that together with the x-axis form a container, such that the container contains the most water.

Return  *the maximum amount of water a container can store*.

 **Notice**  that you may not slant the container.

 

Original
Java
 **Example 1:** 

```
Input: height = [1,8,6,2,5,4,8,3,7]
Output: 49
Explanation: The above vertical lines are represented by array [1,8,6,2,5,4,8,3,7]. In this case, the max area of water (blue section) the container can contain is 49.

```

 **Example 2:** 

```
Input: height = [1,1]
Output: 1

```

 

 **Constraints:** 

- n == height.length
- 2 <= n <= 105
- 0 <= height[i] <= 104

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 84.27%)  
**Memory:** 76.4 MB (beats 95.18%)  
**Submitted:** 2026-12-07T07:58:13.406Z  

```java
class Solution {
    public int maxArea(int[] height) {
       int r=0;
       int i=0;
       int j=height.length-1;
       while(i<j)
       {
         int h=min(height[i],height[j]);
         int b=j-i;
         r=Math.max(r,h*b);
         if(height[i]>height[j])
            j--;
        else
            i++;
       }
       return r;
    }
    static int min(int a,int b)
    {
        if(a>b) return b;
        else return a;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/container-with-most-water/)