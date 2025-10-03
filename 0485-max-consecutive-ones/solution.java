class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
    int value = 0 , max = 0;
    for(int i = 0 ; i<nums.length ; i++)
    {
        if(nums[i] == 1)
        {
            value++;
        }
        else
        {
            max = Math.max(value,max);
            value = 0;
        }
    }
  max = Math.max(value,max);

    return max;
    }
}
