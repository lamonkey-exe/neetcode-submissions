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
    public ListNode reverseList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        } else {
            ListNode t = head.next;
            head.next = null;
            return reverseList(t, head);
        }
    }

    public ListNode reverseList(ListNode head, ListNode prev) {
        ListNode t = head.next;
        head.next = prev;

        if (t == null) {
            return head;
        } else {
            return reverseList(t, head);
        }

    }
}
