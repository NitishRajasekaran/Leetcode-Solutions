class Solution {
    public void moveZeroes(int[] nums) {
        int[] ans = nums;
        int j = 0 ;
        for(int i = 0 ; i < nums.length ; i++)
        {
            if(ans[i] != 0)
            {
                nums[j++] = ans[i];
            }
        }
        for(int i = j ; i<nums.length ; i++)
        {
            nums[i] = 0;
        }
    }
}
