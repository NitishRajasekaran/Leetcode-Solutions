class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> l = new ArrayList<>();
        for(int i = left ; i <= right ; i++)
        {
            int n = i;
            int flag = 0 ;
            while(n > 0)
            {
                if(n%10 == 0)
                {
                    flag = 1 ;
                    break;
                }
               else if((i % (n%10)) != 0)
                {
                    flag = 1 ;
                    break;
                }
                n /= 10;
            }
            if(flag == 0)
            {
                l.add(i);
            }
        }
    return l;
    }
}
