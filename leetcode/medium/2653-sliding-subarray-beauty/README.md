# Sliding Subarray Beauty

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums` containing `n` integers, find the **beauty** of each subarray of size `k`.

The **beauty** of a subarray is the `xth` **smallest integer** in the subarray if it is **negative**, or `0` if there are fewer than `x` negative integers.

Return *an integer array containing* `n - k + 1` *integers, which denote the ***beauty*** of the subarrays **in order** from the first index in the array.*

-

A subarray is a contiguous **non-empty** sequence of elements within an array.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,-1,-3,-2,3], k = 3, x = 2
Output: [-1,-2,-2]
Explanation: There are 3 subarrays with size k = 3. 
The first subarray is [1, -1, -3] and the 2nd smallest negative integer is -1. 
The second subarray is [-1, -3, -2] and the 2nd smallest negative integer is -2. 
The third subarray is [-3, -2, 3] and the 2nd smallest negative integer is -2.
```

 **Example 2:** 

```
Input: nums = [-1,-2,-3,-4,-5], k = 2, x = 2
Output: [-1,-2,-3,-4]
Explanation: There are 4 subarrays with size k = 2.
For [-1, -2], the 2nd smallest negative integer is -1.
For [-2, -3], the 2nd smallest negative integer is -2.
For [-3, -4], the 2nd smallest negative integer is -3.
For [-4, -5], the 2nd smallest negative integer is -4. 
```

 **Example 3:** 

```
Input: nums = [-3,1,2,-3,0,-3], k = 2, x = 1
Output: [-3,0,-3,-3,-3]
Explanation: There are 5 subarrays with size k = 2.
For [-3, 1], the 1st smallest negative integer is -3.
For [1, 2], there is no negative integer so the beauty is 0.
For [2, -3], the 1st smallest negative integer is -3.
For [-3, 0], the 1st smallest negative integer is -3.
For [0, -3], the 1st smallest negative integer is -3.
```

 

 **Constraints:** 

- `n == nums.length `
- `1 <= n <= 105`
- `1 <= k <= n`
- `1 <= x <= k `
- `-50 <= nums[i] <= 50 `

## Solution

**Language:** Java  
**Runtime:** 489 ms (beats 9.75%)  
**Memory:** 182.7 MB (beats 76.90%)  
**Submitted:** 2026-12-17T07:10:12.961Z  

```java
class Solution {
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
        int[] r=new int[nums.length-k+1];
        int index=0;
       
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<k;i++)
        {
            if(nums[i]<0)
                map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
      for(int i=k;i<=nums.length;i++)
      {
        int y=x;
        boolean flag=true;
        for(int j=-50;j<0;j++)
        {
            if(map.containsKey(j))
            {
                y-=map.get(j);
                if(y<=0)
                {
                    r[index++]=j;
                    flag=false;
                    break;
                }
            }
        }
        if(flag)
            r[index++]=0;
        if(i==nums.length) 
            break;
        if(nums[i-k]<0)
        {
            int freq=map.get(nums[i-k]);
            if(freq==1)
            {
               map.remove(nums[i-k]);
            }
            else
            {
                map.put(nums[i-k],freq-1);
            }
        }
        if(nums[i]<0)
             map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        
      }
      return r;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sliding-subarray-beauty/)