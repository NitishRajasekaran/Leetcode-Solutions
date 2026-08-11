class Solution {
    public int minEatingSpeed(int[] piles, int h) {
           int res = 0;
       int low = 1;
       int high = Integer.MIN_VALUE;
       for(int p : piles)
        {
            high = Math.max(high , p);
        }
        while(low <= high){
            int mid = high-(high-low)/2;
            int ho = 0;
            for(int x: piles){
                ho+=Math.ceil((double)x/mid);
            }
            if(ho <= h){
                res =  mid;
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
       
       return res;

    }
}
