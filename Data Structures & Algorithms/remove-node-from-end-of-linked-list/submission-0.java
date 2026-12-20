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
        if (head.next == null) {
            // List has len of 1, n is 1
            return null;
        }

        int len = 0;
        ListNode curr = head;

        while (curr != null) {
            len++;
            curr = curr.next;
        }

        int remove = len - n + 1;  // 1-indexed
        int i = 0;
        ListNode l = head;
        ListNode r = head.next.next;

        while (true) {
            i++;

            if (i == remove) {
                if (i == 1) {
                    // need to remove head
                    l = l.next;
                    return l;
                } else {
                    // general
                    l.next = r;
                    break;
                }
            }

            // Workaround to make sure l and r ptrs have node to remove in between
            if (i < remove - 1) {
                l = l.next;
                r = r.next;
            }
        }

        return head;
    }
}
