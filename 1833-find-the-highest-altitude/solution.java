class Solution {
    public int largestAltitude(int[] gain) {
        int[]  nums = new int[gain.length+1];
        nums[0] = 0;
        int max = Integer.MIN_VALUE ;
        for(int i = 0 ; i < gain.length ; i++)
        {

                nums[i+1] += nums[i]+gain[i];
        }
        for(int i = 0 ; i < nums.length ; i++)
        {
                if(nums[i] > max)
                {
                    max = nums[i];
                }
        }
        return max;
    }
}
