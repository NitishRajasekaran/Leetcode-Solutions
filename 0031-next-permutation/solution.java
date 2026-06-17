class Solution {
    public static void rev(int[] nums , int s , int e)
    {
        while(s < e)
        {
            int temp = nums[s];
            nums[s] =nums[e];
            nums[e] =temp;
            s++;
            e--;
        }
    }
    public void nextPermutation(int[] nums) {
       int piv = -1 ;
       int n = nums.length;
       for(int i = n-2 ; i >= 0; i--)
       {
        if(nums[i+1] > nums[i])
        {
            piv = i;
            break;
        }
    
       
       }
           if(piv == -1){
            rev(nums, 0 , n-1);
            return;
        }

        for(int i = n-1 ; i > piv ; i--)
        {
            if(nums[i] > nums[piv])
            {
                int t = nums[i];
                nums[i] = nums[piv];
                nums[piv] = t;
                break;
            }
        }
        rev(nums , piv+1 , n-1);
    }
}
