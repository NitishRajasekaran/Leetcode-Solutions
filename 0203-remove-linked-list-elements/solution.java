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
    ListNode ans = new ListNode(0,head);
    ListNode ln =  ans ;
    while (ln != null)
    {
        while(ln.next != null && ln.next.val == val)
        {
            ln.next = ln.next.next;
        }
      ln = ln.next;
    }    
    return ans.next;
    }
}
