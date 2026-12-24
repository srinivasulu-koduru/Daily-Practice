# Move Zeroes

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array `nums`, move all `0`'s to the end of it while maintaining the relative order of the non-zero elements.

 **Note** that you must do this in-place without making a copy of the array.

 

Original
Java
 **Example 1:** 

```
Input: nums = [0,1,0,3,12]
Output: [1,3,12,0,0]

```

 **Example 2:** 

```
Input: nums = [0]
Output: [0]

```

 

 **Constraints:** 

- `1 <= nums.length <= 104`
- `-231 <= nums[i] <= 231 - 1`

 

 **Follow up:** Could you minimize the total number of operations done?

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 35.37%)  
**Memory:** 47.3 MB (beats 35.98%)  
**Submitted:** 2026-12-24T16:30:12.466Z  

```java
class Solution {
    public void moveZeroes(int[] nums) {
        int i=0;
        int j=0;
        while(i<nums.length)
        {
        while(i<nums.length-1&&nums[i]==0)
        {
            i++;
        }
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
        i++;
        j++;
    }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/move-zeroes/)