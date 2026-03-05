class Solution {
    public int maxProfit(int[] prices) {
        int k = prices[0];int sum = 0;
     for(int i = 0 ; i<prices.length ; i++)
     {
        if(k < prices[i])
        {
            sum += prices[i]-k;
        }
    k = prices[i];
     }   
     return sum ;
    }
}
