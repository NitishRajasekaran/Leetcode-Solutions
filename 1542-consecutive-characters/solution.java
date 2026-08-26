class Solution {
    public int maxPower(String s) {
        int max = 0 ;
        int n = s.length();
        char[] ch = s.toCharArray();
        int i = 0 , j = i+1;
        int res = 1;
        while(i < n && j < n)
        {
            if(ch[i] == ch[j])
            {
                while(j < n)
                {
                    if(ch[i] == ch[j])
                        j++;
                    else 
                        break;
                }
                res = Math.max(res,j-i);
                i= j ;
                j = i+1;
            }
            else
            {
                i++;
                j++;
            }
        }
        return res;
    }
}
