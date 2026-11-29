# Automorphic Number 26

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

An Automorphic Number is a number whose square ends with the number itself.

For example:

5² = 25 → Automorphic

6² = 36 → Automorphic

25² = 625 → Automorphic

7² = 49 → Not Automorphic

 **Input Format** 

A single positive integer N.

 **Constraints** 

-1 ≤ N ≤ 10^9

 **Output Format** 

Print YES if N is Automorphic; otherwise, print NO.

 **Sample Input 0** 

```
5

```

 **Sample Output 0** 

```
YES

```

## Solution

**Language:** C  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T05:07:10.521Z  

```c
#include <stdio.h>
#include <string.h>
#include <math.h>
#include <stdlib.h>

int main() {
long long n;
scanf("%lld",&n);
long long temp=n;
int len=0;
while(temp!=0)
{
    len++;
    temp/=10;
}
long long sq=n*n;
int r=0;
int a=1;
while(len!=0)
{
    int digit=sq%10;
     r=digit*a+r;
     a=a*10;
     sq/=10;
     len--;
}
if(r==n) printf("YES");
else printf("NO");
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/automorphic-number-26-2/problem)