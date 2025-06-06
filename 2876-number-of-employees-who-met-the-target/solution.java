class Solution {
    public int numberOfEmployeesWhoMetTarget(int[] nums, int target) {
        int flag =0 ;
        for(int i  =0 ; i<nums.length ; i ++)
        {
            if(target == nums[i] || target < nums[i])
            {
                flag ++;
            }
        }
        if(flag == 0)
        return 0;
        return flag;
    }
}
