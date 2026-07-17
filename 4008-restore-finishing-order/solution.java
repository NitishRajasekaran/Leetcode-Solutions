class Solution {
    int[] nums;
    public int[] recoverOrder(int[] order, int[] friends) {
        Set<Integer> hs = new HashSet<>();
        for(int f : friends) hs.add(f);
        int[] res = new int[hs.size()];
        int in = 0;
        for(int o : order) 
        {if(hs.contains(o))
        res[in++] = o;}
        
       
         return res;
    }
}
