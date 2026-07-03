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
    
    List<List<Integer>> res = new ArrayList<>();
    List<Integer> l = new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        helper(root , targetSum);
        return res;
    }
    void helper(TreeNode root , int t )
    {
        if(root == null) return;
       l.add(root.val);
        if(root.left == null && root.right == null && t == root.val)
        {
            
           
                res.add(new ArrayList<>(l));
       
        }
     
            
            helper(root.left , t - root.val);
            helper(root.right , t -root.val);
            l.remove(l.size()-1);
 
    }
}
