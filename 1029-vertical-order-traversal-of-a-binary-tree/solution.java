/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        Queue<Pair> q = new LinkedList<>();
        if(root ==  null)   return res;
        q.add(new Pair(root,0,0));
        Map<Integer , List<Pair>> hm = new TreeMap<>();
        while(!q.isEmpty())
        {
            int s = q.size();
            for(int i = 0 ; i < s ; i++)
            {
                Pair p = q.poll();
                if(!hm.containsKey(p.hd))
                    hm.put(p.hd , new ArrayList<>());
                hm.get(p.hd).add(p);
                if(p.node.left != null)
                    q.add(new Pair(p.node.left , p.hd-1 , p.lev+1));
                if(p.node.right != null)
                    q.add(new Pair(p.node.right , p.hd+1 , p.lev+1));
            }
        }
        for(List<Pair> l : hm.values())
        {
            Collections.sort(l , (a,b) -> {
                if(a.lev == b.lev)
                    return a.node.val - b.node.val;
                return a.lev-b.lev;}
            );
            List<Integer> list = new ArrayList<>();
            for(Pair p : l)
            {
                list.add(p.node.val);
            }
            res.add(list);
        }
        return res;
    }
    class Pair
    {
        TreeNode node ;
        int hd , lev;
        Pair(TreeNode node , int hd , int lev)
        {
            this.node = node;
            this.hd = hd;
            this.lev = lev;
        }
    }
}
