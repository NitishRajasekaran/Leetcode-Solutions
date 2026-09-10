class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        for(int i[] : dp)
        Arrays.fill(i,-1);
        return Dp(m-1,n-1 ,grid , dp);
    }
    public int Dp(int i , int j ,int[][] grid , int[][] dp){
        if(i == 0 && j == 0)
            return grid[i][j];
        if(i < 0 || j < 0)
            return (int)1e9;
        if(dp[i][j] != -1)  return dp[i][j];
        int left = grid[i][j] + Dp(i,j-1,grid,dp);
        int up = grid[i][j]+ Dp(i-1,j,grid,dp);
        return dp[i][j] = Math.min(left,up);
    }
}
