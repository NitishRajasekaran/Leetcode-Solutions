class Solution {
    public List<List<Integer>> generate(int numRows) {
      
        List<List<Integer>> l1 = new ArrayList<>();
        
        for(int i = 1 ; i<=numRows ; i++)
        {
           int c = 1;
            List<Integer> l2 = new ArrayList<>();
            for(int j = 1 ; j <= i ;j++)
            {
                l2.add(c);
                c = c*(i-j) / j;
            }
            l1.add(l2);
        }
        return l1;
    }
}
