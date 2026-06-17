class Solution {
    public int countNegatives(int[][] grid) {
        int sum = 0 ;
     int row = grid.length; int col = grid[0].length;
     for(int i = 0 ; i < row ; i++)
     {
        int mid = -1 , l = 0 , r = col-1;
        while(l < r)
        {
            mid = l + (r-l)/2;
            if(grid[i][mid] < 0)
                r = mid;
            else
                l = mid+1;
            
        }
        if(grid[i][l] < 0)
            sum += col-l;
     }
     return sum;
    }
}
