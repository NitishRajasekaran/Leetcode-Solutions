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
    List<String> l = new ArrayList<>();
    public  void path(TreeNode root ,String p )
    {
        if(root == null ) return;
        p += root.val;
        if(root.left == null && root.right == null)
        {
            l.add(p);
            return;
        }
        path(root.left , p+"->");
        path(root.right , p+"->");
    }
    public List<String> binaryTreePaths(TreeNode root) {
        path(root , "");

        return l; 
    }
}
