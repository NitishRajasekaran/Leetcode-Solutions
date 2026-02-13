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
 
    public ListNode sortList(ListNode head) {
    ArrayList<Integer> al = new ArrayList<>();
    ListNode cur = head;
    ListNode first =null ;
    ListNode tail = null;
    while (cur != null)
    {
        al.add(cur.val);
        cur = cur.next;
    }
    Collections.sort(al);
    for(int i = 0 ; i < al.size() ; i++ )
    {
        ListNode newNode = new ListNode(al.get(i));
        if(first == null)
        {
            first = tail = newNode;
        }
        else 
        {
            tail.next = newNode ;
            tail = newNode;
        }
       
    }
     return first;
    }
}
