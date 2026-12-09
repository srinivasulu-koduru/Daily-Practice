# Sqrt(x)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a non-negative integer `x`, return  *the square root of* `x` *rounded down to the nearest integer*. The returned integer should be  **non-negative**  as well.

You  **must not use**  any built-in exponent function or operator.

- For example, do not use pow(x, 0.5) in c++ or x ** 0.5 in python.

 

Original
Java
 **Example 1:** 

```
Input: x = 4
Output: 2
Explanation: The square root of 4 is 2, so we return 2.

```

 **Example 2:** 

```
Input: x = 8
Output: 2
Explanation: The square root of 8 is 2.82842..., and since we round it down to the nearest integer, 2 is returned.

```

 

 **Constraints:** 

- 0 <= x <= 231 - 1

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 90.39%)  
**Memory:** 41.5 MB (beats 98.50%)  
**Submitted:** 2026-12-09T16:17:49.286Z  

```java
class Solution {
    public int mySqrt(int x) {
       int left=1;
       int right=x/2;
       if(x<2) return x;
       while(left<=right)
       {
           long  mid=left+(right-left)/2;
           long  s=mid*mid;
           if(s==x)
           {
              return (int)mid;
           }
           else if(s>x)
           {
              right=(int)mid-1;
           }
           else
           {
              left=(int)mid+1;
           }
       } 
       return right;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sqrtx/)