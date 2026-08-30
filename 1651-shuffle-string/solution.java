class Solution {
    public String restoreString(String s, int[] indices) {
        HashMap<Integer , Character> hm = new HashMap<>();
        String res = "";
        for(int i = 0 ; i < s.length() ; i++)
        {
            hm.put(indices[i],s.charAt(i));
        }
        for(int i = 0 ; i < s.length() ; i++)
        {
            char n = hm.get(i);
            res += n;
        }
        return res;
    }
}
