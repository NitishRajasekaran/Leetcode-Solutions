class Solution {

    public int areaOfMaxDiagonal(int[][] dimensions) {
        int max = Integer.MIN_VALUE;int area = 0;
        for(int nums[] : dimensions)
        {
            int dig = nums[0]*nums[0] + nums[1]*nums[1];
            if(max <= dig)
            {
                if(max == dig)
                area = Math.max(area,nums[0]*nums[1]);
                else 
                area = nums[0]*nums[1];
                max = dig;
            }
        }
        return area;
    }

}
