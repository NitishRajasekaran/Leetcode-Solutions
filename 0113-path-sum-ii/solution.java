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
    List<List<Integer>> res  =  new ArrayList<>();
    List<Integer> l = new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int target) {
        helper(root,target);
        return res;
    }
    public  void helper(TreeNode root, int target)
    {
        if(root == null)
        {
           
            return;
        }
        l.add(root.val);
        if(root.left == null && root.right == null && target == root.val)
            {
                
                res.add(new  ArrayList<>(l));
                
            }
        helper(root.left,target-root.val);
        helper(root.right , target - root.val);
        l.remove(l.size()-1);
    }
}
