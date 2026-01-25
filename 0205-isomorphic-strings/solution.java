class Solution {
    public boolean isIsomorphic(String s, String t) {
        Map<Character , Character > hm1 = new HashMap<>();
        Map<Character , Character > hm2 = new HashMap<>();
        for(int i = 0 ; i < s.length() ; i++ )
        {
            char s1 = s.charAt(i);
            char s2 = t.charAt(i);
            if(hm1.containsKey(s1) && hm1.get(s1) != s2)
            {
                return false;
            }
            if(hm2.containsKey(s2) && hm2.get(s2) != s1)
            {
                return false;
            }     
            hm1.put(s1,s2);
            hm2.put(s2,s1);
    
       }
       return true;
     
    }
}
