/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    List<Node> res = new ArrayList<>();
    public void construct(Node node)
    {
        if(node == null)
            return ;
            res.add(node);
        if(node.child != null)
            construct(node.child);
        if(node.next != null)
            construct(node.next);
    }
    public Node flatten(Node head) {
        construct(head);
        int n = res.size();
        for(int i = 0 ; i < n  ; i++)
        {
            Node k = res.get(i);
            k.child = null;
            if(i == 0 )
                k.prev = null;
            else
                k.prev = res.get(i-1);
            if(i == n-1)
                k.next = null;
            else
                k.next=res.get(i+1);
        }
        return head;
    }
}
