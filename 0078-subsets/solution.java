class Solution {
    List<Integer> sol = new ArrayList<>();
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        backtrack(0,nums);
        return res;
    }
    public void backtrack(int i , int[] nums)
    {
        if(i == nums.length)
        {
            res.add(new ArrayList<>(sol));
            return;
        }
        //Dont Pick nums[i]
        backtrack(i+1,nums);
        //Pick nums[i] backtrack and pop
        sol.add(nums[i]);
        backtrack(i+1,nums);
        sol.remove(sol.size()-1);
    }
}
