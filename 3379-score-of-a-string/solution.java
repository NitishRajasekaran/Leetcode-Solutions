class Solution {
    public int scoreOfString(String s) {
        int sum  = 0;
        for(int i = 0 ; i < s.length()-1 ; i++)
        {
           int b1 =  s.charAt(i);
           int b2 =  s.charAt(i+1);
           sum += Math.abs(b1-b2);
           System.out.println(b1 +"," + b2);
        }
        return sum;
    }
}
