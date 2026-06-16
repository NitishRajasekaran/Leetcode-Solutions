class Solution {
    public boolean isPal(String s)
    {
        int l = 0 , r = s.length()-1;
        while(l <= r)
        {
            if(s.charAt(l) != s.charAt(r))return false;
            l++;
            r--;
            
        }
        return true;
    }
    public boolean validPalindrome(String s) {
        int l = 0 , r= s.length()-1;
        while(l <= r)
        {
            if(s.charAt(l) == s.charAt(r))
            {
                l++;
                r--;
            }
            else
            {
                String s1 = s.substring(0,l)+s.substring(l+1,s.length());
                String s2 = s.substring(0,r)+s.substring(r+1,s.length());
                return isPal(s1) || isPal(s2);
            }
            
        }
        return true;
    }
}
