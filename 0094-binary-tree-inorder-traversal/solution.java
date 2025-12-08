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
    public List<Integer> inorderTraversal(TreeNode root) {
        ArrayList<Integer> al = new ArrayList<>();
        in(root,al);
        return al;
    }
    public void in(TreeNode tn , ArrayList<Integer> al)
    {
        if(tn == null)
        {
            return;
        }
        in(tn.left,al);
        al.add(tn.val);
        in(tn.right,al);
    }
}
