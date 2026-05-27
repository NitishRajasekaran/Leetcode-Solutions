class Solution {
    public int mirrorDistance(int n) {
        return Math.abs(n-reverse(n));
    }
    public int reverse(int n )
    {
       if(n/10 ==  0)
       return n;
       String s = new StringBuilder(Integer.toString(n)).reverse().toString();
       return Integer.parseInt(s);
    }

}
