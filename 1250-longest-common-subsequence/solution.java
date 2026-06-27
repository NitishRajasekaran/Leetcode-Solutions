class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        int [][] dp = new int[m][n];
        for(int i[] : dp) Arrays.fill(i,-1);
         return helper(m-1 , n-1 , text1 , text2 , dp);
         
    }
    int helper(int i , int j , String s1 , String s2 , int[][] dp)
    {
        if(i < 0 || j < 0) return 0;
        if(s1.charAt(i) == (s2.charAt(j))) return 1 + helper(i-1,j-1,s1,s2,dp);
        if(dp[i][j] != -1) return dp[i][j];
        else
         return dp[i][j] = Math.max(helper(i-1,j,s1,s2,dp) , helper(i,j-1,s1,s2,dp));
    }
}
