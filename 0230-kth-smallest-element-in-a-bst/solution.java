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
    public int kthSmallest(TreeNode root, int k) {
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        ArrayList<Integer> l = new ArrayList<>(); 
        while(!q.isEmpty())
        {
            TreeNode node = q.poll();
            l.add(node.val);
            if(node.left != null)
                q.add(node.left);
            if(node.right != null)
                q.add(node.right);

        }
        Collections.sort(l);
        return l.get(k-1);
    }
}
