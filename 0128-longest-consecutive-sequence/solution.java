class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int c = 0 ;int max = 0;int min = Integer.MIN_VALUE;
        for(int i = 0 ; i < nums.length ; i++){
            
            if(nums[i] ==min+1)
            {
                c++;
                min = nums[i];
            }
            else if(nums[i] != min){
                c= 1;
                min = nums[i];
            }
          
           max = Math.max(max , c);
           
        }
        return max;
    }
}
