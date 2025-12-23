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
    public int maxLevelSum(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        List<Integer> l = new ArrayList<>();
        while(!q.isEmpty())
        {
            int s = 0;
            int size = q.size();
            for(int i = 0 ; i<size ;i++)
            {
                TreeNode n = q.poll();
                 s += n.val ;
                if(n.left != null)
                {
                    q.add(n.left);
                }
                if(n.right != null)
                {
                    q.add(n.right);
                }
            }
        l.add(s);            
        }
        int max = Integer.MIN_VALUE;
        for(int i = 0 ; i<l.size() ; i++)
        {
            if(l.get(i)> max)
            {
                max = l.get(i);
            }
        }
        return l.indexOf(max)+1;
    }
}
