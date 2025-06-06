class Solution {
    public int findGCD(int[] nums) {
        Arrays.sort(nums);
        int x = nums[0];int n = nums.length ;
        int y = nums[n-1];
        while (x!=y)
        {
            if (x>y)
            x = x - y ;
            else if (y>x)
            y = y - x ;
        }
        return x ;
    }
}
