class Solution {
    public int maxFreqSum(String s) {
        HashMap<Character,Integer> v = new HashMap<>();int m1 = 0 , m2  = 0;
        HashMap<Character,Integer> c = new HashMap<>();
        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch== 'u')
            {
                 m1 = Math.max(v.getOrDefault(ch,0)+1 , m1);
                v.put(ch, v.getOrDefault(ch,0)+1);
            }
                else{
                m2 = Math.max(m2,c.getOrDefault(ch,0)+1)   ;     
                c.put(ch , c.getOrDefault(ch,0)+1);
                }
        }
       
        return m1+m2;

    }
}
