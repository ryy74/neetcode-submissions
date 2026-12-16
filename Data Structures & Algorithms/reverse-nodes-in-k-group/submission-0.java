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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode left = head;
        ListNode right = left;

        for (int i = 1; i < k; i++) {
            if (right != null) {
                right = right.next;
            } else {
                return left;
            }
        }

        if (right == null) {
            return left;
        }

        ListNode nh = right.next;
        right.next = null;
        ListNode rev = reverse(left);
        left.next = reverseKGroup(nh, k);
        return rev;
    }

    private ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
}
