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
    public boolean isPalindrome(ListNode head) {
        ArrayList<Integer> al = new ArrayList<>();
        ListNode ln = new ListNode();int sum = 0 ;
        ln = head;
        while(ln != null)
        {
            al.add(ln.val);
            ln = ln.next;
        }
        
        if(al.size() == 0 || al.size() == 1)
        {
            return true;
        }
      
       int i = 0 , j= al.size()-1;
       while(i<j)
       {
        if(al.get(i) == al.get(j))
        {
               i++;
            j--;
            continue;
         
        }
        else
        {
            return false;
        }
        
       }
       return true;

    }
}
