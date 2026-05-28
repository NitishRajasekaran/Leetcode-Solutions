class Solution {
    public int[] concatWithReverse(int[] nums) {
        int[] num = new int[2*nums.length];
        int in = nums.length;
        for(int i = 0 ;  i < nums.length ; i++)
            num[i] = nums[i];
        for(int i = nums.length-1 ; i >=
         0 ; i--)
        num[in++] =nums[i];
        return num;
    }
}
