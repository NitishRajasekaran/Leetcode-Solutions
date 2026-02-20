class Solution {
    public int[] singleNumber(int[] nums) {
        int in = 0 ;
       
        int[] result = new int[2];
        for(int i = 0 ; i < nums.length  ; i++)
        {
             boolean foun = false;
            for(int j = 0 ; j < nums.length ; j++)
            {
                if(i != j && nums[i] == nums[j])
                {
                    foun = true;
                    break;
                }
            }
             if(!foun)
        {
            result[in++] = nums[i];
        }
        }
       return result ;
    }
}
