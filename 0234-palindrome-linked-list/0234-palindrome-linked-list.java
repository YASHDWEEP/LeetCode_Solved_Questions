// /**
//  * Definition for singly-linked list.
//  * public class ListNode {
//  *     int val;
//  *     ListNode next;
//  *     ListNode() {}
//  *     ListNode(int val) { this.val = val; }
//  *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
//  * }
//  */
// // /

//     //     public ListNode reverseLinkList(ListNode head){
//     //         if (head == null || head.next == null){
//     //             return head ; 
//     //         }
//     //         ListNode newHead = reverseLinkList(head.next) ; 
//     //         ListNode front = head.next ; 
//     //         front.next = head ; 
//     //         head.next = null ; 
//     //         return newHead ; 
//     //     }
//     //     public boolean isPalindrome(ListNode head) {
//     //         ListNode slow = head;
//     //         ListNode fast = head;
//     //         while (fast.next != null && fast.next.next != null) {
//     //             slow = slow.next;
//     //             fast = fast.next.next;
//     //         }
//     //         ListNode newHead = reverseLinkList(slow.next);
//     //         ListNode first = head;
//     //         ListNode second = newHead;

//     //         while (second != null) {
//     //             if (first.val != second.val) {
//     //                 return false;
//     //             }
//     //             second = second.next;
//     //             first = first.next;
//     //         }
//     //         return true;
//     //     }
//     // }
// class Solution {
//     public boolean isPalindrome(ListNode head) {
//         Stack<Integer> Stack = new Stack<>(); 
//         ListNode temp = head ; 
//         while (temp != null ){
//             Stack.push(temp.val); 
//             temp = temp.next ; 
//         }
//         temp = head ; 
//         while (temp != null ){
//             if (temp.val != Stack.pop()){
//                 return false ; 
//             }
//             temp = temp.next ; 
//         }
//         return true  ; 
//     }
// }
class Solution {
    public boolean isPalindrome(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;
        ListNode reverse = null;

        // Find middle and reverse first half
        while (fast != null && fast.next != null) {

            ListNode temp = slow;

            slow = slow.next;
            fast = fast.next.next;

            temp.next = reverse;
            reverse = temp;
        }

        // Skip middle for odd length
        if (fast != null) {
            slow = slow.next;
        }

        // Compare both halves
        while (slow != null && reverse.val == slow.val) {

            slow = slow.next;
            reverse = reverse.next;
        }

        return slow == null;
    }
}