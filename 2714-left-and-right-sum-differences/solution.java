class Solution {
    public int[] leftRightDifference(int[] nums) {
        int sl = 0 , sr = 0;
        int[] l = new int[nums.length];
        int[] r = new int[nums.length];
        int n = nums.length;
        for(int i = 0 ; i < n ; i++)
        {
            l[i] = 0;
            r[i] = 0;
            for(int j = 0 ; j < i ; j++ )
            {
                    l[i] += nums[j];
            }
            for(int j = n-1 ;j > i ; j--)
                r[i] += nums[j];
        }
        for(int i = 0 ;  i < n ; i++)
        nums[i] = Math.abs(l[i]-r[i]);
        return nums;
    }
}
