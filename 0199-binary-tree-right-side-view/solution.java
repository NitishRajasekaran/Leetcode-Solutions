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
    public List<Integer> rightSideView(TreeNode root) {
    
            Queue<TreeNode> q = new LinkedList<>();
            q.add(root);
            List<Integer> l = new ArrayList<>();
            if (root == null)
            return l;
            while(!q.isEmpty())
            {
                int s = q.size();
                for(int i = 0 ; i < s ;  i++)
                {
                    TreeNode cur = q.poll();
                   if(i == s-1)
                    l.add(cur.val);
                    if(cur.left != null)
                        q.add(cur.left);
                    if(cur.right != null)
                        q.add(cur.right);
                }
               
            }
            return l;
            }
}
