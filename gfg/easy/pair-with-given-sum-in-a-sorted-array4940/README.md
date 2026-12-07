# Count Sum Pairs in Sorted

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer  **target**  and an array  **arr[]**. Find number of pairs in arr[] which sums up to target. It is given that the elements of the arr[] are in sorted order.

 **Note:**   Pairs should have elements of distinct indexes. 

 **Examples :** 

```
Input: arr[] = [-1, 1, 5, 5, 7], target = 6
Output: 3
Explanation: There are 3 pairs which sum up to 6 : {1, 5}, {1, 5} and {-1, 7}.

```

```
Input: arr[] = [1, 1, 1, 1], target = 2
Output: 6
Explanation: There are 6 pairs which sum up to 2 : {1, 1}, {1, 1}, {1, 1}, {1, 1}, {1, 1} and {1, 1}.
```

```
Input: arr[] = [-1, 10, 10, 12, 15], target = 125
Output: 0
Explanation: There is no such pair which sums up to 125.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T10:57:08.482Z  

```java
class Solution {
    int countPairs(int arr[], int target) {
        //  Code Here
        int count=0;
        int i=0;
        int j=arr.length-1;
        while(i<j)
        {
            int sum=arr[i]+arr[j];
            if(sum<target)
            {
               i++;
            }
            else if(sum>target)
            {
                j--;
            }
            else
            {
                if(arr[i]==arr[j])
                {
                    int n=j-i+1;
                    count+=n*(n-1)/2;
                    break;
                }
                int left_count=1;
                int right_count=1;
                while(i+1<j&&arr[i]==arr[i+1])
                {
                    left_count++;
                    i++;
                }
                while(j-1>i&&arr[j]==arr[j-1])
                {
                    right_count++;
                    j--;
                }
                count+=left_count*right_count;
                i++;
                j--;
            }
        }
        return count;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/pair-with-given-sum-in-a-sorted-array4940/1)