class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] ans = new int[nums.length];int n = nums.length;
       for(int i = 0 ; i < n ; i++ )
       {
            ans[i] = 1;
       }
       int left = 1 ;
       for(int i = 0 ; i < n ; i++)
       {
            ans[i] *= left;
            left *= nums[i];
       }
       int rit =1;
       for(int i = n-1 ; i >= 0 ; i--)
       {
        ans[i] *= rit;
        rit *= nums[i];
       }
        
        return ans;
    }
}
