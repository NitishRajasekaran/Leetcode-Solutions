class Solution {
    List<List<String>> res = new ArrayList<>();
    List<String> l = new ArrayList<>();
    public List<List<String>> partition(String s) {
        helper(0 ,  s);
        return res;
    }
    void helper(int i ,   String s){
      if(i == s.length())
      {
        res.add(new ArrayList<>(l));
        return;
      }
      for(int end = i+1 ; end <= s.length() ; end++){
        if(isPal(s, i , end-1)){
            l.add(s.substring(i,end));
            helper(end , s);
            l.remove(l.size()-1);
        }
      }
    }
    boolean isPal(String s , int st , int end)
    {
        
        while(st < end){
            if(s.charAt(st) != s.charAt(end))
            return false;
            st++;
            end--;
        }
        return true;
    }
}
