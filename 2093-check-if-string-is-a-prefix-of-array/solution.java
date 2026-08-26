class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String k = "";
        for(String str : words)
        {
           k += str;
           if(k.length() > s.length() )
                return false;
            if(!s.startsWith(k))
                return false;
            if(s.equals(k))
                return true;
        }
        return false;
    }
}
