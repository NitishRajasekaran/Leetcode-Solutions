class Solution {
    public boolean isSubsequence(String s, String t) {
        int i = 0 ; int j = 0;int c = 0 ;
        while(i != s.length() && j != t.length())
        {
            if(s.charAt(i) == t.charAt(j))
            {
                c++;
                i++;
               
        }
           j++;
        }
        System.out.println(j);
        return c == s.length();
    }
}
