class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length;
        int col = matrix[0].length;
        outer : for(int i =0 ; i < row ; i++)
        {
            for(int j = col-1 ; j >= 0; j--)
            {
                if(matrix[i][j] < target)
                {
                      continue outer ;
                }
                else if(matrix[i][j] > target)
                {
                    continue ;
                }
                else
                {
                    
                    return true;
                }
            }
        }
        return false;
    }
}
