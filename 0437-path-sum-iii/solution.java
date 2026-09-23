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
    int ans = 0;
    public int pathSum(TreeNode root, int target) {
        if(root == null)    return 0;
        Stack<TreeNode> st = new Stack<>();
        st.push(root);
        while(!st.isEmpty())
        {
            TreeNode node = st.pop();
            dfs(node,0,target);
            if(node.left != null)
                st.push(node.left);
            if(node.right != null)
                st.push(node.right);
        }
        return ans;

    }
    public  void dfs(TreeNode root , long sum , int target)
    {
        if(root == null)
            return ;
        sum += root.val;
        if(sum == target)
            ans++;
        dfs(root.left,sum,target);
        dfs(root.right,sum,target);

    }
}
