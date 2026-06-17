class Solution {
    public int trap(int[] h) {
        int l = 0 , r = h.length-1;
        int lMax = 0, rMax = 0;
        int water = 0;
        while(l < r)
        {
            if(h[l] <= h[r])
            {
                if(lMax > h[l])
                    water += lMax-h[l];
                else
                    lMax = h[l];
                l++;
            }
            else
            {
                if(rMax > h[r])
                    water += rMax-h[r];
                else
                    rMax = h[r];
                r--;
            }
        }
        return water;
    }
}
