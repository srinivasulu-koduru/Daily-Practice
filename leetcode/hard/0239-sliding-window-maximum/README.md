# Sliding Window Maximum

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given an array of integers `nums`, there is a sliding window of size `k` which is moving from the very left of the array to the very right. You can only see the `k` numbers in the window. Each time the sliding window moves right by one position.

Return *the max sliding window*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,3,-1,-3,5,3,6,7], k = 3
Output: [3,3,5,5,6,7]
Explanation: 
Window position Max
--------------- -----
[1 3  -1] -3 5  3 6  7 3
 1 [3 -1 -3] 5 3  6 7       3
 1 3 [-1 -3 5] 3 6  7 5
 1 3  -1 [-3 5  3] 6 7       5
 1 3  -1 -3 [5 3  6] 7 6
 1 3  -1 -3 5 [3 6  7] 7

```

 **Example 2:** 

```
Input: nums = [1], k = 1
Output: [1]

```

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-104 <= nums[i] <= 104`
- `1 <= k <= nums.length`

## Solution

**Language:** Java  
**Runtime:** 81 ms (beats 9.21%)  
**Memory:** 143.1 MB (beats 72.27%)  
**Submitted:** 2026-12-21T15:06:47.938Z  

```java
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] r=new int[nums.length-k+1];
        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->(nums[b]-nums[a]));
        int index=0;
         for(int i=0;i<k;i++)
         {
            pq.offer(i);
         }
         r[index++]=nums[pq.peek()];
         for(int i=k;i<nums.length;i++)
         {
             int start=i-k+1;
             pq.offer(i);
             while(!pq.isEmpty()&&pq.peek()<start)
             {
                pq.poll();
             }
             r[index++]=nums[pq.peek()];
         }
        return r;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sliding-window-maximum/)