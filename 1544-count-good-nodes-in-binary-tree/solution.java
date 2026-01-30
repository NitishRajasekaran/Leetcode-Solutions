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
    public int goodNodes(TreeNode root) {
        int count = 0 ;
        Queue<TreeNode> q = new LinkedList<>();
        Queue<Integer> maxQ = new LinkedList<>();

        q.add(root);
        maxQ.add(root.val);

        while (!q.isEmpty()) {
            TreeNode node = q.poll();
            int gn = maxQ.poll();

            if (node.val >= gn)
                count++;

            int newMax = Math.max(gn, node.val);

            if (node.left != null) {
                q.add(node.left);
                maxQ.add(newMax);
            }

            if (node.right != null) {
                q.add(node.right);
                maxQ.add(newMax);
            }
        }
        return count;
    }
}
