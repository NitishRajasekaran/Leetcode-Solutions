class Solution {
    public int climbStairs(int n) {
       int n0 = 1;
       int n1 = 2;int fib =0;
       for(int i = 0 ; i<n-2 ;i++)
       {
            fib = n0+n1;
            n0 = n1;
            n1=fib;
       }
       if(n==2)
       {
        return 2;
       }
       else if(n==1)
       {
        return 1;
       }
       return fib;
    }
}


