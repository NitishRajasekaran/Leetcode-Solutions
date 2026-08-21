class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int c = 0 ;
        Set<Character> set = new HashSet<>();
        for(int i = 0 ; i < allowed.length(); i++)
        {
            set.add(allowed.charAt(i));
        }

        for(String k : words)
        {
            int flag = 1;
            for(int j = 0 ; j < k.length() ; j++)
            {
                if(!set.contains(k.charAt(j)))
                    {
                        flag = 0;
                        break;
                    }
            }
            c += flag;
        }
        return c;
    }
}
