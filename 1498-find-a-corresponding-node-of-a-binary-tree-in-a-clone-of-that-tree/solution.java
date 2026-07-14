/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    public final TreeNode getTargetCopy(final TreeNode o, final TreeNode c, final TreeNode t) {
       TreeNode res = null;
       if(o == t) return c;
       if(o.left != null)
       {
        res = getTargetCopy(o.left , c.left ,t);
        if(res != null ) return res;
       }
       if(o.right != null)
       {
        res =  getTargetCopy(o.right , c.right , t);
       } return res;
    }
}
