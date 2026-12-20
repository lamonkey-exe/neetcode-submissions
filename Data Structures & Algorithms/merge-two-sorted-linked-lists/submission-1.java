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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) {
            return list2;
        } else if (list2 == null) {
            return list1;
        } else {
            if (list1.val <= list2.val) {
                return mergeTwoLists(list1.next, list2, list1, list1);
            } else {
                return mergeTwoLists(list1, list2.next, list2, list2);
            }
        }
    }

    public ListNode mergeTwoLists(ListNode head1, ListNode head2, ListNode curr, ListNode start) {
        if (head1 == null && head2 == null) {
            return start;
        } else if (head1 == null && head2 != null) {
            curr.next = head2;
            return mergeTwoLists(head1, head2.next, head2, start);
        } else if (head1 != null && head2 == null) {
            curr.next = head1;
            return mergeTwoLists(head1.next, head2, head1, start);
        } else {

            if (head1.val <= head2.val) {
                curr.next = head1;
                return mergeTwoLists(head1.next, head2, head1, start);
            } else {
                curr.next = head2;
                return mergeTwoLists(head1, head2.next, head2, start);
            }

        }
    }
}