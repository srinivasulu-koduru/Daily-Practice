/* Structure of Linked List Node
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}*/

class Solution {
    public boolean searchKey(Node head, int key) {
        // Code here
        Node t=head;
        while(t!=null)
        {
            if(t.data==key)
                return true;
            t=t.next;
        }
        return false;
    }
}