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
    List<String> res = new ArrayList<>();
    public List<String> binaryTreePaths(TreeNode root) {
        helper(root,"");
        return res;
    }
    public void helper(TreeNode root , String path)
    {
        if(root == null)
            return;
        path += root.val;
        if(root.left == null && root.right == null  )
            res.add(path);
        helper(root.left,path+"->");
        helper(root.right,path+"->");
    }
}
