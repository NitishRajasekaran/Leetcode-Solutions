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
    public int widthOfBinaryTree(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        Map<TreeNode , Integer> hm = new HashMap<>();

        if(root == null)
            return 0;

        int max = 0;
        q.add(root);
        hm.put(root,1);
        while(!q.isEmpty())
        {
            int s = q.size();
            int st = 0;
            int end = 0 ;
            for(int i = 0 ; i < s ; i++)
            {
                TreeNode cur = q.poll();
                if(i == 0 ) st = hm.get(cur);
                if(i == s-1) end = hm.get(cur);
                if(cur.left != null)
                {
                    q.add(cur.left);
                    hm.put(cur.left , 2*hm.get(cur));
                }
                if(cur.right != null)
                {
                    q.add(cur.right);
                    hm.put(cur.right , 2*hm.get(cur)+1);
                }
            }
            int w = end-st+1;
            max = Math.max(max,w);
        }
        return max;
    }
}
