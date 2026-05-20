class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length ;
        int n = grid[0].length;
        int island = 0;
        Queue<int[]> q = new LinkedList<>();
        for(int i = 0 ; i <  m ; i++)
        {
            for(int j = 0 ; j < n ; j++)
            {
                if(grid[i][j] == '1')
                {
                    island++;
                    q.offer(new int[]{i,j});
                    grid[i][j] = '0';
                
                while(!q.isEmpty())
                {
                    int[] curr = q.poll();
                    int r = curr[0];
                    int c = curr[1];
                    if(r+1 < m && grid[r+1][c] == '1')
                    {
                        grid[r+1][c] = '0';
                        q.offer(new int[]{r+1,c});
                    }
                     if(r-1 >= 0 && grid[r-1][c] == '1')
                    {
                        grid[r-1][c] = '0';
                        q.offer(new int[]{r-1,c});
                    }
                     if(c+1 < n && grid[r][c+1] == '1')
                    {
                        grid[r][c+1] = '0';
                        q.offer(new int[]{r,c+1});
                    }
                     if(c-1 >= 0 && grid[r][c-1] == '1')
                    {
                        grid[r][c-1] = '0';
                        q.offer(new int[]{r,c-1});
                    }
                }
                }
            }
        }
        return island;
    }
}
