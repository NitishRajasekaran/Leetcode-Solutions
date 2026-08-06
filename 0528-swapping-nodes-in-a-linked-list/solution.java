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
    public ListNode swapNodes(ListNode head, int k) {
        
        ListNode slow = head;
        ListNode  fast = head;
        ListNode  f = head;
        for(int i = 1 ; i < k ; i++){
            f = f.next;
            fast = fast.next;
        }
        while(f != null && f.next != null)
        {
            slow = slow.next;
            f = f.next;
        }
        int temp = fast.val;
        fast.val = slow.val;
        slow.val = temp;
    
          return head;


        
    }

}
