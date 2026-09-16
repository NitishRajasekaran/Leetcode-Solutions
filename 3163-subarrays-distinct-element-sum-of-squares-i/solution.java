class Solution {
    public int sumCounts(List<Integer> nums) {
        int sum  = 0 , len  = nums.size();
        for(int i = 0 ; i < len ; i++)
        {
            boolean[] seen = new boolean[101];
            int dist = 0 ;
            for(int j = i ; j <len ; j++)
            {
                int num = nums.get(j);
                if(!seen[num])
                {
                    seen[num] = true;
                    dist++;
                }
                sum += dist*dist;
            }
        }
        return sum;
    }
}
