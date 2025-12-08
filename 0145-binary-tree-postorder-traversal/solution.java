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
    public List<Integer> postorderTraversal(TreeNode root) {
        ArrayList<Integer> al = new ArrayList<>();        post(root,al);
        return al;
    }
    public void post(TreeNode tn , ArrayList<Integer> al)
    {
        if(tn == null)
        {return ;}
        post(tn.left , al );
        post(tn.right , al );
        al.add(tn.val);
            
    }

}
