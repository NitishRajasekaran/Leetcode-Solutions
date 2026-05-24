class Solution {
    public int candy(int[] nums) {
        int n = nums.length;
        int sum = 0 ;
        int can[] = new int[n];
        Arrays.fill(can,1);
        for(int i = 1 ; i < n ; i++)
        {
            if(nums[i] > nums[i-1])
            {
                can[i] = can[i-1]+1;
            }
        }
        for(int i = n-1 ; i > 0 ; i--)
        {
            if(nums[i - 1] > nums[i])
            can[i-1] = Math.max(can[i-1] , can[i]+1);
        }
        for(int i = 0 ; i < n ; i++)
        sum += can[i];
        return sum;
        }
}
