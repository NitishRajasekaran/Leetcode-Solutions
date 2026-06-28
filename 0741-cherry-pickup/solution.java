class Solution {
    int[][][] dp;int n;
    public int cherryPickup(int[][] grid) {
     n = grid.length;
     dp = new int[n][n][n];
     for(int x[][] : dp)
     for(int y[] : x) Arrays.fill(y,-1);
    return  Math.max(0,helper(0,0,0,grid));   
    }
     int helper(int r1 , int c1 , int r2, int[][] grid)
 {
    int c2 = r1+c1 - r2;
    if(r1 >= n || r2 >= n || c1 >= n || c2 >= n) return Integer.MIN_VALUE;
    if( r1 == n-1 && c1 == n-1) return grid[r1][c1] ;
    if(grid[r1][c1] == -1|| grid[r2][c2 ] == -1) return Integer.MIN_VALUE;
    if(dp[r1][c1][r2] != -1) return dp[r1][c1][r2] ; 
    int cherries = 0;
    if(r1 == r2 && c1 == c2) cherries += grid[r1][c2];
    else
     cherries += grid[r1][c1] + grid[r2][c2];
     int best = Math.max(Math.max(helper(r1+1,c1,r2+1,grid),helper(r1,c1+1,r2,grid)),
                            Math.max(helper(r1+1,c1,r2,grid),helper(r1,c1+1,r2+1,grid)));
    if(best == Integer.MIN_VALUE) return dp[r1][c1][r2] = Integer.MIN_VALUE;
    return dp[r1][c1][r2] = best+cherries;
 }
}
