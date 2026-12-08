# Maximum Network Stability

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

A network monitoring system records whether a connection is active or inactive every minute.

The array contains:

1 – Connection is active.

0 – Connection is inactive.

The monitoring system can temporarily recover at most K inactive minutes.

Find the maximum number of consecutive active minutes that can be achieved after recovering at most K inactive minutes.

 **Input Format** 

First line: An integer N representing the number of minutes.

Second line: N space-separated integers containing only 0s and 1s.

Third line: An integer K representing the maximum number of inactive minutes that can be recovered.

 **Constraints** 

1 <= N <= 100000

0 <= K <= N

arr[i] is either 0 or 1

 **Output Format** 

Print a single integer representing the maximum number of consecutive active minutes that can be achieved.

 **Sample Input 0** 

```
11
1 1 1 0 0 0 1 1 1 1 0
2

```

 **Sample Output 0** 

```
6

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T08:29:08.310Z  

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
        int k=sc.nextInt();
        int max_c=0;
        for(int i=0;i<n;i++)
        {
            int z_c=0;
            for(int j=i;j<n;j++)
            {
                if(a[j]==0)
                {
                    z_c++;
                }
                if(z_c>k)
                    {
                        break;
                    }
                    max_c=Math.max(max_c,j-i+1);
            }
             
        }
        
        System.out.println(max_c);
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/maximum-network-stability/problem)