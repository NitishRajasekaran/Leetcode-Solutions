class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] index = {-1,-1};
        int i = 0 , j = nums.length - 1;
        while(i <= j)
        {
            if(nums[i] == target && nums[j] == target)
            {
                index[0] = i;
                index[1] = j;
                break;
            }
            else if(nums[i] == target)
            {
                j--;
            }
            else if(nums[j] == target)
            {
                i++;
            }
            else
            {
                i++ ; 
                j--;
            }
        }
        return index;
    }
}
