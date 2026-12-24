# Linked List End Insertion

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given the **head** of a Singly Linked List and a value **x**, insert that value **x** at the end of the LinkedList and return the **head** of the modified Linked List.

 **Examples :** 

```
Input: x = 6,
   
Output: 1 -> 2 -> 3 -> 4 -> 5 -> 6
Explanation: We can see that 6 is inserted at the end of the linkedlist.
   

``` ```
Input: x = 1,
   
Output: 4 -> 5 -> 1
Explanation: We can see that 1 is inserted at the end of the linked list.
      

```

## Solution

**Language:** Java  
**Runtime:** 1.99 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T04:49:27.502Z  

```java
/*
class Node{
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
}
*/
class Solution {
    public Node insertAtEnd(Node head, int x) {
        // code here
        Node t=head;
        Node r=new Node(x);
         if(head==null)
        {
          head=r;
          return head;
        }
        while(t.next!=null)
        {
            t=t.next;
        }
        t.next=r;
        return head;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/linked-list-insertion-1587115620/1)