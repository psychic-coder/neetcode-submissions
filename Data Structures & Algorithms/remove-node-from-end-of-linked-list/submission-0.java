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
        ListNode li=head;
        int length=0;
        while(li!=null){
            length++;
            li=li.next;
        }
        length=length-n;
        if(length==0)
        {
            return head.next;
        }
        int curr=0;
        li=head;
        while(curr<length-1){
                  curr++;
            li=li.next;
        }
        li.next=li.next.next;
            return head;
    }
}
