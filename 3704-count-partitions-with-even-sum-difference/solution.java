class Solution {
    public int countPartitions(int[] nums) {
        int sum = 0 ;
        for(int i = 0 ; i < nums.length ; i++)
        {
            sum += nums[i];
        }
        int c = 0;
        int s = 0 ;
        for(int i = 0 ; i < nums.length-1 ; i++)
        {
            s += nums[i];
            if(Math.abs(sum-2*s) % 2 == 0)
                c++;
        }
        return c;
    }
}
