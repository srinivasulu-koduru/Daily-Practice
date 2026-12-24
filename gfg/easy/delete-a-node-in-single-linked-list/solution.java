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