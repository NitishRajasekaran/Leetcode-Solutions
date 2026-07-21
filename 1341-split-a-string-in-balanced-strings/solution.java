class Solution {
    public int balancedStringSplit(String s) {
        int sum = 0 ;int tk = 0;
        for(int i = 0 ; i < s.length() ; i++)
        {
            if(tk == 0)
            sum += 1;
            if(s.charAt(i) == 'R')
                tk++;
            else 
            tk--;
        }
        return sum;
    }
   
}
