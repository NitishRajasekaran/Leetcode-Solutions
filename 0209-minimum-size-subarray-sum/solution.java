class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min = Integer.MAX_VALUE;
        int left = 0 ;int cur = 0;
        for(int right = 0 ; right < nums.length ; right++){
            cur += nums[right];
             while( cur >=  target)
             {
                min = Math.min(min , right-left+1);
                cur -= nums[left];
                left++;
             }
        }
       return min == Integer.MAX_VALUE ? 0 : min;
    }
    
}
