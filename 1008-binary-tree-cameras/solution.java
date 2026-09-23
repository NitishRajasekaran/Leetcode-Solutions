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
    int res = 0;
    public int minCameraCover(TreeNode root) {
        return (dfs(root)<1 ? 1 :0)+res;
    }

    public int dfs(TreeNode root)
    {
        if(root == null)
            return 2;
        int l = dfs(root.left ),r = dfs(root.right);
        if(l == 0 || r == 0)
        {
            res++;
            return 1;
        }
        return l==1 || r == 1 ? 2 : 0;
    }
}
