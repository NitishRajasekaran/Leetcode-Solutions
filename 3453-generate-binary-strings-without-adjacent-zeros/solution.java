class Solution {
    List<String> res = new ArrayList<>();
    public List<String> validStrings(int n) {
        backtrack(n,"" ,-1);
        return res;
    }
    public void backtrack(int n , String str , int last)
    {
        if(str.length() == n)
        {
            res.add(str);
            return;
        }
        backtrack(n,str+"1",1);
        if(last != 0)
        backtrack(n,str+"0",0);
    }
}
