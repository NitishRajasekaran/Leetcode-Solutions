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
    public ListNode reverseList(ListNode head) {
     
           ListNode prev = null;
  ListNode current = head;
  ListNode next = null;

  while (current != null) {
      next = current.next;   // store next
      current.next = prev;   // reverse pointer
      prev = current;        // move prev forward
      current = next;        // move current forward
  }

  return prev; // new head
    }
}
