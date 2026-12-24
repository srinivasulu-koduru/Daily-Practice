# Linked List Delete at Position

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given the **head** of a linked list and an integer **x**, delete the node at position x and return the updated head of the linked list.

 **Note** : Positions use 1-based indexing. If the only node is deleted, the list becomes empty and nothing is printed for it.

 **Examples:** 

```
Input: x = 4,

Output: 1 -> 2 -> 3 -> 5
Explanation: After deleting the node at the 4th position, the linked list is as

``` ```
Input: x = 6,

Output: 2 -> 5 -> 7 -> 8 -> 99
Explanation: After deleting the node at 6th position, the linked list is as

```

## Solution

**Language:** Java  
**Runtime:** 0.82 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T05:41:00.681Z  

```java
/* Structure of a Linked List node
class Node {
    int data;
    Node next;
    Node(int d) {
        this.data = d;
        this.next = null;
    }
}*/

class Solution {
    Node deleteNode(Node head, int x) {
        // code here
        Node t=head;
        if(x==1)
        {
            head=head.next;
            t.next=null;
            return head;
        }
        while(x>2)
        {
            t=t.next;
            x--;
        }
        Node y=t.next;
        t.next=y.next;
        y.next=null;
        return head;
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/delete-a-node-in-single-linked-list/1)