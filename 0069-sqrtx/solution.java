class Solution {
    public int mySqrt(int x) {
        int in = 1;int i = 0;
        while(x > 0)
        {
            i++;
            x -= in;
            in +=  2;
        }
        return x == 0 ? i : i-1 ;
    }
}
