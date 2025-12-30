class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int h  = 0 , l = 0 , pcount = 0 , n = nums.length;
        int[] high = new int[n] , low = new int[n] , result = new int[n];
        for(int num  : nums)
        {
            if(num < pivot )
                low[l++] = num;
            else if (num == pivot )
                pcount++;
            else
                high[h++] = num;
        }
       int index = 0;
        for(int i = 0 ; i < l ; i++  )
        {
            result[index++] = low[i];
            
        }
        for(int i = 0 ; i < pcount ; i++)
        {
            result[index++] = pivot; 
            
        }
        for(int i = 0 ; i < h ; i++ )
        {
            result[index++] = high[i];
        }
        return result;
    }
}
        
       
