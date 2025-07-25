class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] sum = new int[nums.length];
        for(int i = 0 ; i<nums.length ; i++)
        {
            for(int j = 0 ; j <nums.length ;j++)
            {
                if(i==j)
                {
                    continue;
                }
                if(nums[i] > nums[j])
                {
                    sum[i] += 1;
                }
                else
                {
                    sum[i] += 0;
                }
            }
        }
        return sum;
    }
}
