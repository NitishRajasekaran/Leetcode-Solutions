class Solution {
    List<Integer> l = new ArrayList<>();
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] can, int t) {
       Arrays.sort(can);
        helper(0,can,t);
       
        return res;
    }
    void helper(int i , int[] c , int t ){
     if(t == 0)
            {
                res.add(new ArrayList<>(l));
                return;
            }
    if(i == c.length)
        {
            return;
        }
        for(int k = i ; k < c.length ; k++){
            if(c[k] > t)break;
            if(k > i && c[k] == c[k-1]) continue;
            l.add(c[k]);
            helper(k+1,c,t-c[k]);
            l.remove(l.size()-1);
        }
     
    }
}
