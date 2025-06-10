class Solution {
    public boolean isPowerOfFour(int n) {
     if(n<=0)
    {
        return false ;
    }
    long m = 1;
    while(m<n)
    {
        m = m * 4;
    }
    return m == n ;   
    }
}
