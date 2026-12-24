/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int len=0;
        ListNode t=head;
        
        while(t!=null)
        {
            t=t.next;
            len++;
        }
        int index=len-n;
        t=head;
        if(index==0)
        {
            head=head.next;
            t.next=null;
            return head;
        }
        t=head;
        while(index>1)
        {
            t=t.next;
            index--;
        }
        ListNode y=t.next;
        t.next=y.next;
        y.next=null;
        return head;

    }
}