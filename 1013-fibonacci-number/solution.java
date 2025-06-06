class Solution {
    public int fib(int n) {
        int x =0, y = 1; int z ;
        for ( int i = 0 ; i<n ; i++)
        {
            z = x + y;
            x = y;
            y = z;
        }
        return x ; 
    }
}
