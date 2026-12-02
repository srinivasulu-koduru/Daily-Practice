# Factorial Trailing Zeroes

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer `n`, return  *the number of trailing zeroes in* `n!`.

Note that `n! = n  *(n - 1)*  (n - 2)  *...*  3  *2*  1`.

 

Original
Java
 **Example 1:** 

```
Input: n = 3
Output: 0
Explanation: 3! = 6, no trailing zero.

```

 **Example 2:** 

```
Input: n = 5
Output: 1
Explanation: 5! = 120, one trailing zero.

```

 **Example 3:** 

```
Input: n = 0
Output: 0

```

 

 **Constraints:** 

- 0 <= n <= 104

 

 **Follow up:**  Could you write a solution that works in logarithmic time complexity?

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 88.33%)  
**Memory:** 41.7 MB (beats 73.51%)  
**Submitted:** 2026-12-02T09:46:07.108Z  

```java
class Solution {
    public int trailingZeroes(int n) {
        int a=5;
        int r=0;
        while(n/a!=0)
        {
            r+=n/a;
            a*=5;
        }
        return r;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/factorial-trailing-zeroes/)