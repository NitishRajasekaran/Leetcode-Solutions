class Solution {
    List<String> res = new ArrayList<>();
    
    public List<String> generateParenthesis(int n) {
        helper(0,0,n , "");
        return res;
    }
    void helper(int l , int r ,int n , String s)
    {
        if(s.length() == n*2) {
            res.add(s);
            return;
        }
        if(l < n)
        {
          
            helper(l+1 , r ,n , s+"(");
        }
        if(r < l )
        {
         
            helper(l,r+1, n , s+")");
        }
    }
}
