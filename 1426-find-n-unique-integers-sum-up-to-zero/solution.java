class Solution {
    public int[] sumZero(int n) {
        int[] nums = new int[n];int sum = 0;
        for(int i = 1; i < n ; i++)
        {
            sum += i;
            nums[i-1] = i;
        }
        nums[n-1] = -sum;
        return nums;
    }
}
