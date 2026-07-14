class Solution {
    public boolean check(int[] piles , int mid , int h){
              int t = 0;
    for(int p : piles){
        t += (int)Math.ceil((double)p / (double)mid);
    }
    if(t <= h) return true;
    else return false;
    }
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
            if(check(piles , mid , h)){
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
