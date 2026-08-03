class Solution {
    public int threeSumClosest(int[] nums, int t) {
        int n = nums.length;
        int res = nums[0] + nums[1] + nums[2];
        Arrays.sort(nums);
        for(int i = 0 ; i < nums.length ; i++){
            int l = i+1;
            int r = n-1;
            while(l < r )
            {
                int sum = nums[i] + nums[l] + nums[r];
                if(sum == t)
                    return sum;
                if(Math.abs(sum-t) < Math.abs(res-t))
                    res = sum;
                if(sum < t )
                    l++;
                else 
                    r--;
            }

        }
        return res;
    }
}
