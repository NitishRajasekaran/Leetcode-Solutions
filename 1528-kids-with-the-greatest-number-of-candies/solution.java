class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extra) {
        int max = 0;
       for(int i : candies){
        max = Math.max(max,i);
       }
       List<Boolean> res = new ArrayList<>();
     
        for(int i =0 ; i < candies.length ; i++){
         res.add(extra+candies[i] >= max);
        }
       return res;
    }
}
