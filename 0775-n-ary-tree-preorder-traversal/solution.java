/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public void pre(List<Integer> l , Node root)
    {
        if(root == null) return;
        l.add(root.val);
        for(int i = 0 ; i < root.children.size() ; i++)
        {
            pre(l,root.children.get(i));
        }
    
    }
    public List<Integer> preorder(Node root) {
        List<Integer> l =  new ArrayList<>();
        pre(l,root);
        return l;
    }
}
