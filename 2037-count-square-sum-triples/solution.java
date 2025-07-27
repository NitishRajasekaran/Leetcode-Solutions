class Solution {
    public int countTriples(int n) {int sum = 0;
        for(int i = 1 ; i<=n ; i++)
        {
            for(int j = 1 ; j<=n ; j++)
            {
                int c = i*i + j*j ;
                int s = (int)Math.sqrt(c);
                if(s <= n && s*s == c)
                {
                    sum++;
                }
            }
        }
        return sum;
    }
}
