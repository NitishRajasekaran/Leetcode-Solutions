class Solution {
    List<Integer> sol = new ArrayList<>();
    int sum = 0;
    public int subsetXORSum(int[] nums) {
        backtrack(0,nums);
        return sum;
    }
    public void backtrack(int i , int[] nums)
    {
        if(i == nums.length)
        {
            tot(sol);
            return;
        }
        backtrack(i+1,nums);
        sol.add(nums[i]);
        backtrack(i+1,nums);
        sol.remove(sol.size()-1);

    }
    public void tot(List<Integer> sol)
    {
        int temp = 0;
        for(int i : sol)
        temp ^= i;
        sum += temp;
    }
}
