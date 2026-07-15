class Solution {
    public int gcdOfOddEvenSums(int n) {
        int od = n*n;
        int eve = n*(n+1);
        return gcd(od, eve);
    }
    int gcd(int a , int b){
        if(a == 0 ) return b;
        if(b == 0) return a;
        if(a == b) return a;
        if( a > b) return gcd(a-b,b);
        return gcd(a,b-a);

    }
}
