# Minimum Deletions for At Most K Distinct Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a string `s` consisting of lowercase English letters, and an integer `k`.

Your task is to delete some (possibly none) of the characters in the string so that the number of **distinct** characters in the resulting string is **at most** `k`.

Return the **minimum** number of deletions required to achieve this.

 

Original
Java
 **Example 1:** 

 **Input:** s = "abc", k = 2

 **Output:** 1

 **Explanation:** 

- `s` has three distinct characters: `'a'`, `'b'` and `'c'`, each with a frequency of 1.
- Since we can have at most `k = 2` distinct characters, remove all occurrences of any one character from the string.
- For example, removing all occurrences of `'c'` results in at most `k` distinct characters. Thus, the answer is 1.

 **Example 2:** 

 **Input:** s = "aabb", k = 2

 **Output:** 0

 **Explanation:** 

- `s` has two distinct characters (`'a'` and `'b'`) with frequencies of 2 and 2, respectively.
- Since we can have at most `k = 2` distinct characters, no deletions are required. Thus, the answer is 0.

 **Example 3:** 

 **Input:** s = "yyyzz", k = 1

 **Output:** 2

 **Explanation:** 

- `s` has two distinct characters (`'y'` and `'z'`) with frequencies of 3 and 2, respectively.
- Since we can have at most `k = 1` distinct character, remove all occurrences of any one character from the string.
- Removing all `'z'` results in at most `k` distinct characters. Thus, the answer is 2.

 

 **Constraints:** 

- `1 <= s.length <= 16`
- `1 <= k <= 16`
- `s` consists only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 44 ms (beats 5.20%)  
**Memory:** 46.2 MB (beats 5.20%)  
**Submitted:** 2026-12-22T10:24:14.194Z  

```java
class Solution {
    public int minDeletion(String s, int k) {
        Integer[] freq=new Integer[26];
        Arrays.fill(freq, 0);
        for(int ch:s.toCharArray())
        {
             freq[ch-'a']++;
        }
        Arrays.sort(freq, Collections.reverseOrder());
        int count=0;
        for(int num:freq)
        {
            if(num!=0)
                count++;
        }
        int k1=count-k;
        if(k1<=0) return 0;
        int r=0;
        int j=25;
        for(int i=0;i<=25;i++)
        {
            System.out.print(freq[i]+" ");
        }
        System.out.println(k1);
        while(k1!=0)
        {
            if(j>=0&&freq[j]!=0)
            {
                r+=freq[j];
                  k1--;
            }
            j--;
        }
        return r;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/)