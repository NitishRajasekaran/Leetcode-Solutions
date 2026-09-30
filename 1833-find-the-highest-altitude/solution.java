class Solution {
    public int largestAltitude(int[] gain) {
        int[] nums = new int[gain.length+1];
        nums[0] = 0;
        int max = Integer.MIN_VALUE;
        for(int i = 0 ; i < gain.length ; i++)
        {
            nums[i+1] = gain[i]+nums[i];

        }
        for(int i : nums)
        {
            max = Math.max(i,max);
        }
        return max!=Integer.MIN_VALUE ? max : -1;
    }
}
