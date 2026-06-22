class Solution {
    List<List<Integer>> res = new ArrayList<>();
    List<Integer> l = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        backtrack(nums);
        return res;
    }
   void backtrack(int[] nums)
    {
        if(nums.length == l.size())
        {
            res.add(new ArrayList<>(l));
            return;
        }
        for(int i = 0; i < nums.length ; i++)
        {
            if(l.contains(nums[i]))
            continue;
            l.add(nums[i]);
            backtrack(nums);
            l.remove(l.size()-1);
        }
    }
}
