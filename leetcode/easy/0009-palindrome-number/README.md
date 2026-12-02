# Palindrome Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer `x`, return `true` if `x` is a  **palindrome**, and `false` otherwise.

 

Original
Java
 **Example 1:** 

```
Input: x = 121
Output: true
Explanation: 121 reads as 121 from left to right and from right to left.

```

 **Example 2:** 

```
Input: x = -121
Output: false
Explanation: From left to right, it reads -121. From right to left, it becomes 121-. Therefore it is not a palindrome.

```

 **Example 3:** 

```
Input: x = 10
Output: false
Explanation: Reads 01 from right to left. Therefore it is not a palindrome.

```

 

 **Constraints:** 

- -231 <= x <= 231 - 1

 

 **Follow up:**  Could you solve it without converting the integer to a string?

## Solution

**Language:** Java  
**Runtime:** 17 ms (beats 12.05%)  
**Memory:** 45.6 MB (beats 38.42%)  
**Submitted:** 2026-12-02T09:29:39.790Z  

```java
class Solution {
    public boolean isPalindrome(int x) {
        int rev=0;
        int temp=x;
        if(temp<0) return false;
        while(temp>0)
        {
            int digit=temp%10;
            if(rev>Integer.MAX_VALUE/10||(rev==Integer.MAX_VALUE/10&&digit>7))
                return false;
            if(rev<Integer.MIN_VALUE/10||(rev==Integer.MIN_VALUE/10&&digit<8))
                return false;
            rev=rev*10+digit;
            temp/=10;
        }
        return rev==x;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/palindrome-number/)