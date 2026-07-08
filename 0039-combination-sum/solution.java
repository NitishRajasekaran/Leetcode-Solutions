class Solution {
    List<Integer> l = new ArrayList<>();
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        helper(candidates , target , 0  );
        return res;
    }
    void helper(int[] c , int t , int i)
    {
        if(i == c.length )
        {
            if(t == 0 )
            {
                res.add(new ArrayList<>(l));
            }
            return;
        }
        if(c[i] <= t)
        {
            l.add(c[i]);
            helper(c,t-c[i],i);
            l.remove(l.size()-1);
        }
        helper(c,t,i+1);
    }
}
