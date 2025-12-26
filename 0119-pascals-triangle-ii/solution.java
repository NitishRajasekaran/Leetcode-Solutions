class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> l1 = new ArrayList<>();
        
        for(int i = 1 ; i<=rowIndex+1 ; i++)
        {
           long c = 1;
            List<Integer> l2 = new ArrayList<>();
            for(int j = 1 ; j <= i ;j++)
            {
                l2.add((int)c);
                c = c*(i-j) / j;
            }
            l1.add(l2);
        }
        return l1.get(rowIndex);
        
    }
}
