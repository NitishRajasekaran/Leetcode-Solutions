class Solution {
    public int numberOfPairs(int[] nums1, int[] nums2, int k) {
        int c = 0 ;
        for(int i = 0 ; i < nums1.length ; i++){
            for(int j = 0  ; j < nums2.length ; j++ ){
                if(check(nums1[i] , nums2[j] , k))
                    c++;
            }
        }
        return c;
    }
    boolean check(int i , int j , int k){
        if(i%(j*k) == 0)
            return true;
        return false;
    }
}
