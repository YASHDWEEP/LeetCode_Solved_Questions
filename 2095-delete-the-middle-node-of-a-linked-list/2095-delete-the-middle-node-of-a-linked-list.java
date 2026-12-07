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
    public ListNode deleteMiddle(ListNode head) {
        // int count = 0;
        // ListNode temp = head;
        // if (head.next == null || head == null) {
        //     return null;
        // }
        // while (temp != null) {
        //     temp = temp.next;
        //     count++;
        // }
        // int mid = (count / 2);
        // temp = head;
        // while (mid != 1) {
        //     mid--;
        //     temp = temp.next;
        // }

        // ListNode Mid = temp.next;
        // temp.next = Mid.next;
        // Mid.next = null;
        // return head;
        if (head.next == null)
            return null;
        ListNode pre = head,
                slow = head,
                fast = head;
        while (fast != null && fast.next != null) {
            pre = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        pre.next = slow.next;
        return head;
    }
}