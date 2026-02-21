class Solution {
    public int countPrimeSetBits(int left, int right) {
        int count = 0 ;
        for(int i = left ; i <= right ; i++ )
        {
            if(isPrime(Integer.toBinaryString(i)))
            {
                count++;
            }
        }
        return count ;
    }
    public boolean isPrime(String s )
    {
        int count  = 0 ;
        char[] ch = s.toCharArray();
         for (int i = 0 ; i < s.length() ; i++)
         {
            if(ch[i] == '1')
            {
                count++;
            }
         }
         if(count <= 1)
         {
            return false;
         }
            for(int i = 2; i*i <= count ; i++)
            {
                if(count % i == 0 )
                {
                    return false;
                }
            }
            return true ;
    }
}
