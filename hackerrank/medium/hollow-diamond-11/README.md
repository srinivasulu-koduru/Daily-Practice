# Hollow Diamond 11

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer N, print a hollow diamond star pattern with 2 * N - 1 rows.

The first half of the diamond should contain N rows, starting with a single star at the top and increasing in width.

The second half should contain N - 1 rows, decreasing in width to form the bottom half of the diamond.

 **Input Format** 

A single integer N, representing the number of rows in the upper half of the diamond, including the middle row

 **Constraints** 

1<=N<=50

 **Output Format** 

Print the hollow diamond star pattern consisting of exactly 2 * N - 1 rows

 **Sample Input 0** 

```
4

```

 **Sample Output 0** 

```
   *
   ** 
  ** 
 ** 
  ** 
   ** 
   *

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T04:51:20.285Z  

```java
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++)
        {
            for(int s1=1;s1<=n-i;s1++)
                System.out.print(" ");
            for(int j=1;j<=2*i-1;j++)
                if(j==1||j==2*i-1)
                    System.out.print("*");
                else 
                    System.out.print(" ");
             for(int s1=1;s1<=n-i;s1++)
                System.out.print(" ");
            System.out.println();
        }
        for(int i=n-1;i>=1;i--)
        {
            for(int s1=1;s1<=n-i;s1++)
                System.out.print(" ");
            for(int j=1;j<=2*i-1;j++)
                if(j==1||j==2*i-1)
                    System.out.print("*");
                else 
                    System.out.print(" ");
             for(int s1=1;s1<=n-i;s1++)
                System.out.print(" ");
            System.out.println();
        }
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/hollow-diamond-11/problem)