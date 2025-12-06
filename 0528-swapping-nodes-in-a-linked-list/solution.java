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
   int length = 0 ;int ti ;
   ListNode p1 = null;
   ListNode p2 = null;
   ListNode dummy = head;
   while(dummy != null)
   {
    length++;
    dummy = dummy.next ;
   }
   ti = length - k+1;
   dummy = head;length =0;
   while(dummy != null)
   {
    length++;
    if(k == length)
    {
        p1 = dummy;
    }
   if(ti == length)
    {
        p2 = dummy;
    }
  dummy = dummy.next;
   }
   int temp = p1.val ;
   p1.val = p2.val ;
   p2.val = temp ;
  return head;
    }
}
