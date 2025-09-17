class Solution {
    public int tribonacci(int n) {
                int n1 = 0 , n2 = 1 , n3 =1 ;
                int fib = 0;
                for(int i = 0; i<n-2; i++)
                {
                    fib = n1+n2+n3;
                    n1 =n2;
                    n2 = n3;
                    n3 = fib;
                }
                if(n==1 || n==2)
                {
                    return 1;
                }
                return fib;

    }
}
