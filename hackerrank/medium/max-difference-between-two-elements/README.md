# Max Difference Between two elements

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array of size N, find the maximum positive difference between any two elements such that the larger element appears after the smaller element in the array.

You must select two different indices i and j, where i comes before j.

The difference is calculated as:

```
Difference = A[j] - A[i]

```

If no positive difference exists, print -1.

 **Input Format** 

The first line contains an integer N, representing the number of elements in the array.

The second line contains N space-separated integers representing the array elements.

 **Constraints** 

2<=N<=10^5 -10^9<=A[i]<=10^9

 **Output Format** 

Print a single integer representing the maximum positive difference. If no positive difference exists, print -1.

 **Sample Input 0** 

```
6
7 1 5 3 6 4

```

 **Sample Output 0** 

```
5

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T05:21:00.493Z  

```java
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        int r=-1;
        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                    int diff=a[j]-a[i];
                     r=Math.max(r,diff);
            }
        }
        System.out.println(r);
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/max-difference-between-two-elements/problem)