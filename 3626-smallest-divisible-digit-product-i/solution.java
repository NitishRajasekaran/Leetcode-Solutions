class Solution {
    public int smallestNumber(int n, int t) {
        int res = 0 ;
        for(int i = n ; i <= 100 ; i++){
            int prod = p(i);
            if(prod%t == 0)
            {
                res = i ;
                 break;
            }
        }
        return res;
    }
    public int p(int og){
    int prod = 1;
    while(og > 0)
    {
        prod *= (og%10);
        og /= 10;
    }
    return prod;
    }
}
