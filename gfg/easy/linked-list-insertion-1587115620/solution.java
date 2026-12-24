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