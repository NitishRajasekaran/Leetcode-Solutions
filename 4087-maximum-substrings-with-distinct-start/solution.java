class Solution {
    public int maxDistinct(String s) {
        int count = 0 ;
        boolean[] seen = new boolean[26];
        int n = s.length();
        for(int i = 0 ; i < n ;i++)
        {
            if(!seen[s.charAt(i) - 'a'])
            {
                seen[s.charAt(i)-'a'] = true;
                count++;
                if(count == 26)
                    return 26;
            }
        }
        return count;
    }
}
