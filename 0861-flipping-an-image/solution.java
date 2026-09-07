class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int n = image.length;
        int[][] res = new int[n][n];
        for(int i = 0 ; i < n ; i++)
        {
            int in = 0;
            for(int j = n-1 ; j >= 0 ; j--)
            {
                res[i][in++] = image[i][j]^1;
            }
        }
        return res;
    }
}
