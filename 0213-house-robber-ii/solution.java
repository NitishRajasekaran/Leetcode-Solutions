class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1)
            return nums[0];
        if(n == 0)
            return 0;
        int dp[] = new int[n];
        int h1[] = new int[n-1];
        int h2[] = new int[n-1];
        for(int i = 0 ; i < n-1 ; i++)
            h1[i] = nums[i];
        for(int i = 1; i < n ; i++)
            h2[i-1] = nums[i];
         Arrays.fill(dp,-1);
        int ans1 = Dp(n-2 , h1 , dp);
         Arrays.fill(dp,-1);
        int ans2 = Dp(n-2 , h2 , dp );
         return Math.max(ans1,ans2);
    }
    public int Dp(int i , int[] nums , int[] dp)
    {
        if(i == 0 )
            return nums[i];
        if(i < 0)
            return 0;
        if(dp[i] != -1)
            return dp[i];
        int rob = nums[i] + Dp(i-2 ,  nums , dp);
        int not = Dp(i-1 , nums , dp);
        return dp[i] = Math.max(rob,not);
    }
}
