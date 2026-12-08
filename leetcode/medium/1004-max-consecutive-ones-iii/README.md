# Max Consecutive Ones III

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a binary array `nums` and an integer `k`, return  *the maximum number of consecutive* `1` *'s in the array if you can flip at most*  `k` `0`'s.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,1,0,0,0,1,1,1,1,0], k = 2
Output: 6
Explanation: [1,1,1,0,0,1,1,1,1,1,1]
Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.
```

 **Example 2:** 

```
Input: nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1], k = 3
Output: 10
Explanation: [0,0,1,1,1,1,1,1,1,1,1,1,0,0,0,1,1,1,1]
Bolded numbers were flipped from 0 to 1. The longest subarray is underlined.

```

 

 **Constraints:** 

- 1 <= nums.length <= 105
- nums[i] is either 0 or 1.
- 0 <= k <= nums.length

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 78.81%)  
**Memory:** 54.5 MB (beats 71.72%)  
**Submitted:** 2026-12-08T09:16:56.230Z  

```java
class Solution {
    public int longestOnes(int[] arr, int k) {
         int i=0;
        int zero_count=0;
        int max_c=0;
        for(int j=0;j<arr.length;j++)
        {
            if(arr[j]==0)
                zero_count++;
            while(zero_count>k)
            {
                if(arr[i]==0)
                {
                    zero_count--;
                }
                i++;
            }
            max_c=Math.max(max_c,j-i+1);
        }
        return max_c;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/max-consecutive-ones-iii/)