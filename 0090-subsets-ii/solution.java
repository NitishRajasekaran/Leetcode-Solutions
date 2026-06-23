class Solution {
    HashSet<List<Integer>> res = new HashSet<>();
    List<Integer> l = new ArrayList<>();
    
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        backtrack(0,nums);
        List<List<Integer>> sol= new ArrayList<>(res);
        return sol;
    }
    void backtrack(int i , int[] nums)
    {
        if(i == nums.length)
        {    res.add(new ArrayList<>(l));
        return;
        }
        l.add(nums[i]);
        backtrack(i+1,nums);
        l.remove(l.size()-1);
        backtrack(i+1 , nums);
    }
}
