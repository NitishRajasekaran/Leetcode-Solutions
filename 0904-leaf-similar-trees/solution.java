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
    List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        tree(root1 , l1);
        tree(root2 , l2);
        if(l1.size() != l2.size()) return false;
        // for(int i = 0 ; i < l1.size() ; i++)
        // {
        //     if(l1.get(i) != l2.get(i))
        //     return false;
        // }
        // return true;
        return l1.equals(l2);
    }
    void tree(TreeNode root , List<Integer> l)
    {
        if(root.left == null && root.right == null) {
            l.add(root.val);
            return;
        }
        if(root.left != null)
        {
            tree(root.left , l);
        }
        if(root.right != null){
            tree(root.right , l);
        }
    }
}
