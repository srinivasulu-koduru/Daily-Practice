# Container With Most Water(Array)

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an array of non-negative integers representing the heights of vertical lines drawn on a coordinate plane. The width between any two adjacent lines is 1 unit.

Find two lines that, together with the x-axis, form a container that can hold the maximum amount of water.

The amount of water a container can store is determined by:

- The distance between the two lines.
- The height of the shorter line.

Your task is to determine the maximum amount of water that can be contained.

 **Input Format** 

- The first line contains an integer N, the number of elements in the array.
- The second line contains N space-separated integers representing the heights of the lines.

 **Constraints** 

- 2 ≤ N ≤ 100000
- 0 ≤ height[i] ≤ 10000

 **Output Format** 

- Print a single integer representing the maximum amount of water that can be stored.

 **Sample Input 0** 

```
9
1 8 6 2 5 4 8 3 7

```

 **Sample Output 0** 

```
49

```

 **Explanation 0** 

Choose the lines with heights 8 and 7.

- Width = 8 - 1 = 7
- Height = min(8, 7) = 7

Water stored = 7 × 7 = 49

Therefore, the maximum amount of water that can be stored is 49.

 **Sample Input 1** 

```
2
1 1

```

 **Sample Output 1** 

```
1

```

 **Explanation 1** 

Only one container can be formed.

Water stored = 1 × 1 = 1

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T05:11:17.826Z  

```java
import java.io.*;
import java.util.*;

public class Solution {
    static int min(int a,int b)
    {
        if(a<b) return a;
        else return b;
    }

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        int i=0;
        int j=a.length-1;
        int r=0;
        while(i<j)
        {
            int w=j-i;
            int h=min(a[i],a[j]);
            int l=w*h;
            if(r<l) r=l;
            if(a[i]<a[j]) i++;
            else j--;
        }
       System.out.println(r); 
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/container-with-most-waterarray-1/problem)