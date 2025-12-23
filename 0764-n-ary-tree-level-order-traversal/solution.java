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
    public List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> l1 = new ArrayList<>();
        Queue<Node> q  = new LinkedList<>();
        if(root == null)
        {
            return l1;
        }
        q.add(root);
        while(!q.isEmpty())
        {
            int size = q.size();
            List<Integer> l2 = new ArrayList<>();
            for(int k = 0 ; k<size ; k++)
            {
            Node n = q.poll();
            l2.add(n.val);
                for(int i = 0 ; i < n.children.size() ; i++)
                {
                    if(n.children.get(i) != null)
                    {
                        q.add(n.children.get(i));
                    }
                }
            }
             l1.add(l2);
        }
        return l1;
    }
}
