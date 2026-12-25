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
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }

        ListNode merged = lists[0]; 
        for (int i = 1; i < lists.length; i++) {
            merged = mergeTwo(merged, lists[i]); 
        }
        return merged;
    }

    private ListNode mergeTwo(ListNode node1, ListNode node2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        while (node1 != null && node2 != null) {
            if (node1.val <= node2.val) {
                curr.next = node1;
                node1 = node1.next;
            } else {
                curr.next = node2;
                node2 = node2.next;
            }
            curr = curr.next;
        }

        curr.next = (node1 != null) ? node1 : node2;
        return dummy.next;
    }
}

