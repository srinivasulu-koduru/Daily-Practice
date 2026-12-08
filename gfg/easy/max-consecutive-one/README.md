# Max Same Consecutive

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]** consisting of only 0’s and 1’s, return count of the maximum number of consecutive 1’s or 0’s present in the array. 

 **Examples:** 

```
Input: arr[] = [0, 1, 0, 1, 1, 1, 1]
Output: 4
Explanation: The maximum number of consecutive 1’s in the array is 4 from index 3-6.
```

```
Input: arr[] = [0, 0, 1, 0, 1, 0]
Output: 2
Explanation: The maximum number of consecutive 0’s in the array is 2 from index 0-1.
```

```
Input: arr[] = [0, 0, 0, 0]
Output: 4
Explanation: The maximum number of consecutive 0’s in the array is 4.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T07:03:46.534Z  

```java
class Solution {
    public int maxConsecBits(int[] arr) {
        // code here
        int zero_count=0;
        int one_count=0;
        int max_count=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==1)
            {
                one_count++;
                max_count=Math.max(one_count,max_count);
                zero_count=0;
            }
            else
            {
                zero_count++;
                max_count=Math.max(zero_count,max_count);
                one_count=0;
            }
        }
        return max_count;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/max-consecutive-one/1)