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
**Runtime:** 15 ms (beats 27.87%)  
**Memory:** 45.5 MB (beats 50.82%)  
**Submitted:** 2026-12-02T09:36:26.569Z  

```java
class Solution {
    public boolean isPalindrome(int x) {
       if(x<0||(x%10==0&&x!=0))
            return false;
        int rev=0;
        while(x>rev)
        {
            rev=rev*10+x%10;
            x/=10;
        }
        return x==rev||x==rev/10;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/palindrome-number/)