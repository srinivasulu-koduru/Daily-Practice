# Max Consecutive 1's with K Flips

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a binary array  **arr[]**  containing only 0s and 1s and an integer  **k**, you are allowed to flip at most  **k**  0s to 1s. Find the maximum number of consecutive  **1's**  that can be obtained in the array after performing the operation at most  **k**  times.

 **Examples:** 

```
Input: arr[] = [1, 0, 1], k = 1
Output: 3
Explanation: By flipping the zero at index 1, we get the longest subarray from index 0 to 2 containing all 1’s.
```

```
Input: arr[] = [1, 0, 0, 1, 0, 1, 0, 1], k = 2
Output: 5
Explanation: By flipping the zeroes at indices 4 and 6, we get the longest subarray from index 3 to 7 containing all 1’s.

```

```
Input: arr[] = [1, 1], k = 2
Output: 2
Explanation: Since the array is already having the max consecutive 1's, hence we dont need to perform any operation. Hence the answer is 2.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T09:15:55.575Z  

```java
class Solution {
    public int maxOnes(int arr[], int k) {
        // code here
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

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximize-number-of-1s0905/1)