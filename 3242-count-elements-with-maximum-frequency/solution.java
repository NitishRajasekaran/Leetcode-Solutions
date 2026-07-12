class Solution {
    public int maxFrequencyElements(int[] nums) {
        int[] arr = new int[101];
        int max = 0 , ans = 0;
        for(int n : nums)
        {
            int i = ++arr[n];
            if( i > max){
                max = i ; ans = i;
            }
            else if ( i == max)
             ans += i;
        }
return ans;
    }
}
