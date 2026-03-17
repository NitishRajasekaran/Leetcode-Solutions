class Solution {
    public String minWindow(String s, String t) {
        int n = s.length() ;
        int m = t.length();
        if(m>n)
        {
            return "";
        }
       HashMap<Character,Integer> tar = new HashMap<>();//target map
        HashMap<Character,Integer> win = new HashMap<>();//sliding window
        for(char c : t.toCharArray())
        {
            tar.put(c,tar.getOrDefault(c,0)+1);
        }
        int left = 0 ;
        int required = tar.size();
        int formed = 0 ;
        int minLen = Integer.MAX_VALUE;
        int start = 0 ;
        for(int right = 0 ;  right < n ; right++)
        {
            char c = s.charAt(right);
            win.put(c,win.getOrDefault(c,0)+1);
            if(tar.containsKey(c) && win.get(c).equals(tar.get(c)))
            {
                formed++;
            }
            //Shrink the window
            while(left <= right && formed == required){
            if(right - left + 1 < minLen)
            {
                minLen = right-left+1;
                start = left ;
            
            }
            char leftChar = s.charAt(left);

            win.put(leftChar,win.get(leftChar)-1);
            if(tar.containsKey(leftChar) && tar.get(leftChar)>win.get(leftChar))
            {
                formed--;
            }
            left++;
            }

        }
    return (minLen == Integer.MAX_VALUE) ? "" : s.substring(start,start+minLen);
    }
}
