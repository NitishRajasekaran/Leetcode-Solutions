class Solution {
    List<List<Integer>> res = new ArrayList<>();
    List<Integer> l = new ArrayList<>();
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        boolean[] used = new boolean[nums.length];
        helper(nums , used);
        return res;
    }
    void helper(int[] nums , boolean[] used){
        if(l.size() == nums.length ){
            res.add(new ArrayList<>(l));
            return;
        }
        for(int i = 0; i < nums.length ; i++){
        if(i > 0 && nums[i] == nums[i-1] && !used[i-1] || used[i])continue;
        l.add(nums[i]);
        used[i] = true;
        helper(nums , used);
        l.remove(l.size()-1);
        used[i] = false;
        
        }

    }
}
