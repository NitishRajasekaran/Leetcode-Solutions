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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        int level = 0 ;
        List<List<Integer>> l1 = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        if(root == null)
        {
            return l1;
        }
        q.add(root);
        while(!q.isEmpty())
        {
            List<Integer> l2 = new ArrayList<>();
            int size = q.size();
            for(int i = 0 ; i < size ; i++)
            {
                TreeNode n = q.poll();
                l2.add(n.val);
                if(n.left != null)
                {
                    q.add(n.left);
                }
                if(n.right != null)
                {
                    q.add(n.right);
                }
            }
            if(level%2 != 0)
            {
                l1.add(l2.reversed());
            }
            else
            {
                l1.add(l2);
            }
            level += 1;
        }
        return l1;
    }

}
