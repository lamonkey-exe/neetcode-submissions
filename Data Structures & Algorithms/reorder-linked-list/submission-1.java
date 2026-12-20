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
    public void reorderList(ListNode head) {
        ListNode node_ptr1 = head;  // slow ptr
        ListNode node_ptr2 = head;  // fast ptr
        ListNode rev_start;  // stores start of reverse half

        // If the list was null or 1 element
        if (head == null || head.next == null) {
            return;
        }

        // Divide list into two halves
        while (true) {
            // Ensure end of forward half ends with null and start of reverse half stored
            // If .next is null, short-circuit eval should immediately go into body
            if (node_ptr2.next == null || node_ptr2.next.next == null) {
                rev_start = node_ptr1.next;
                node_ptr1.next = null;
                break;
            }

            // move the chains
            node_ptr1 = node_ptr1.next;
            node_ptr2 = node_ptr2.next.next;
        }  // fast ptr has reached end, slow ptr is at half point

        System.out.println("Forward half ends at: " + node_ptr1.val);
        System.out.println("Reverse starts at: " + rev_start.val);

        ListNode tail = reverseList(rev_start);
        ListNode for_node = head;
        ListNode rev_node = tail;

        System.out.println("Reverse half starts at: " + rev_node.val);

        while (for_node != null && rev_node != null) {
            ListNode for_temp = for_node.next;
            ListNode rev_temp = rev_node.next;
            for_node.next = rev_node;
            rev_node.next = for_temp;

            for_node = for_temp;
            rev_node = rev_temp;
        }
    }

    // Returns head of reversed list (tail of original)
    // Should never get head as null
    ListNode reverseList(ListNode head) {
        ListNode prev = head;
        ListNode next = head.next;
        ListNode temp;

        while (next != null) {
            temp = next.next;

            next.next = prev;

            prev = next;
            next = temp;
        }

        head.next = null;

        return prev;
    }
}
