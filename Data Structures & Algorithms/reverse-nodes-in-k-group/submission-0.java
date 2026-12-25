class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k <= 1) {
            return head;
        }

        ListNode ptr1 = head;
        ListNode ptr2 = ptr1;

        int p = 1;
        while (p < k && ptr1 != null) { 
            p++;
            ptr1 = ptr1.next;
        }
        if (ptr1 == null) {
            return head;
        }

        ListNode ptr3 = ptr1.next;
        ptr1.next = null;

        ptr1 = reverse(ptr2);
        ptr3 = reverseKGroup(ptr3, k); // Fix: recurse on groups of k instead of reversing all at once

        ListNode ptr4 = ptr1;
        while (ptr4.next != null) {
            ptr4 = ptr4.next;
        }
        ptr4.next = ptr3;
        return ptr1;
    }

    public ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }
        return prev;
    }
}
