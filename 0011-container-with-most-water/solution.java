class Solution {
    public int maxArea(int[] height) {
        int left = 0 , n = height.length , right = n -1 ;
        int lMax = 0 ;
        int water = 0;
        while(left < right)
        {
           
        
            if(height[left] < height[right])
            {
                water = height[left]*(right-left);
                left++;
            }
            else
            {
                water = height[right]*(right-left);
                right--;
            }
            lMax = Math.max(lMax,water);
        
    }
    return lMax;
    }
}
