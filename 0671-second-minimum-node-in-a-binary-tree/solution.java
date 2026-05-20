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
    Set<Integer> l = new LinkedHashSet<>();
    public void find(TreeNode root)
    {
        if(root == null) return;
        l.add(root.val);
        find(root.left);
        find(root.right);
    }
    public int findSecondMinimumValue(TreeNode root) {
        find(root);
        
        List<Integer> l1 = new ArrayList<>(l);
        Collections.sort(l1);
        
        return l1.size() > 1 ? l1.get(1) : -1;
    }
}
