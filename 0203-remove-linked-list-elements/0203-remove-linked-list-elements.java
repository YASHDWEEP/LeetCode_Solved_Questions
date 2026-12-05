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
    public ListNode removeElements(ListNode head, int val) {
        while (head != null && head.val == val) {
            head = head.next;
        }
        if (head == null){
            return null ; 
        }

        ListNode curr = head.next ; 
        ListNode prev = head ;
        while (curr != null) {
            if (curr.val == val) {
                prev.next = curr.next;
            } else {
                prev = curr;
            }
            curr = curr.next;
        }
        return head;
    }
}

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
// class Solution {
//     public ListNode removeElements(ListNode head, int val) {
//         ArrayList<Integer> list = new ArrayList<>(); 
//         ListNode temp = head ; 
//         while (temp != null){
//             if (temp.val != val){
//                 list.add(temp.val); 
//             }
//             temp = temp.next ; 
//         } 
//         ListNode node = new ListNode(0); 
//         ListNode curr = node; 

//         for (int x : list){
//             curr.next = new ListNode(x);
//             curr = curr.next ;  
//         }
//     return node.next ; 
//     }
// }