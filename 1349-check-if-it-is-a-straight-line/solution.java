class Solution {
    public boolean checkStraightLine(int[][] c) {
        int Xs = c[1][0] - c[0][0];
        int Ys = c[1][1] - c[0][1];
        for(int i = 1 ; i < c.length ; i++ )
        {
            int X = c[i][0] - c[i-1][0];
            int Y = c[i][1] - c[i-1][1];
            if(X*Ys != Y*Xs)    return false; 
        }
        return true;
    }
}
