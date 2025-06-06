class Solution {
    public int averageValue(int[] nums) {
        int avg = 0; int flag = 0;
        for(int i =0 ;  i< nums.length ; i++)
        {
           
            if(nums[i]%2 == 0 && nums[i] % 3 == 0)
            {
                avg = avg + nums[i];
                flag ++;
            }
            
        }
        if (flag ==0 )
        return 0 ;
        
       return avg / flag; 
    }
}
