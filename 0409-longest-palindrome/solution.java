class Solution {
    public int longestPalindrome(String s) {
        int count = 0;int f = 0;
        HashMap<Character , Integer> hm = new HashMap<>();
        char[] ch = s.toCharArray();
        for(int i = 0 ; i < s.length(); i++)
        {
            hm.put(ch[i] , hm.getOrDefault(ch[i],0)+1);
        }
        List<Integer> l = new ArrayList<>(hm.values());
        for(Integer i : l)
        {
            if(i%2 == 0)
            {
                count += i;
            }
            else
            {
                f =1 ;
                count += i-1;
        }
        }
        return f == 1 ? count + 1 : count;
    }
}
