/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode t1 = headA, t2 = headB;
        while (t1 != t2) {
            t1 = t1.next;
            t2 = t2.next;
            if (t1 == t2) {
                return t1;
            }
            if (t1 == null) {
                t1 = headB;
            }
            if (t2 == null) {
                t2 = headA;
            }
        }
        return t1;
    }
}
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
/**public class Solution {
    public ListNode collisionpoint(ListNode temp1, ListNode temp2, int d) {
        while (d != 0) {
            d--;
            temp2 = temp2.next;
        }
        while (temp2 != null) {
            if (temp1 == temp2) {
                return temp1;
            }
            temp2 = temp2.next;
            temp1 = temp1.next;
        }
        return null;
    }

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int n1 = 0, n2 = 0;
        ListNode temp1 = headA, temp2 = headB;
        while (temp1 != null) {
            n1++;
            temp1 = temp1.next;
        }
        while (temp2 != null) {
            n2++;
            temp2 = temp2.next;
        }

        temp1 = headA;
        temp2 = headB;
        if (n1 < n2) {
            return collisionpoint(temp1, temp2, n2 - n1);
        } else {
            return collisionpoint(temp2, temp1, n1 - n2);
        }
        // return null;
    }
}*/
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
/**public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        Map<ListNode, Integer> map = new HashMap<>();
        ListNode temp1 = headA;
        ListNode temp2 = headB;
        while (temp1 != null) {
            map.put(temp1, 1);
            temp1 = temp1.next;
        }
        while (temp2 != null) {
            if (map.containsKey(temp2)) {
                return temp2;
            }
            temp2 = temp2.next;
        }
        return null;
    }
}
*/