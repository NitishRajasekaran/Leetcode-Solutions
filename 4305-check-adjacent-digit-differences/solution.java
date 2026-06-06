class Solution {
    public boolean isAdjacentDiffAtMostTwo(String s) {
        char[] ch = s.toCharArray();
        for(int i = 1 ; i < ch.length ; i++)
        {
            int n = Integer.parseInt(String.valueOf(ch[i-1]));
            int m = Integer.parseInt(String.valueOf(ch[i]));
            if( Math.abs(n-m) > 2)
            {
                return false;
            }
        }
        return true;
    }
}
