class Solution {
    public String interpret(String s) {
        String res = "";
        for(int i = 0 ; i < s.length() ; i++){
            if(s.charAt(i) == '(' && s.charAt(i+1) == ')')
            {
                res += "o";
            }
            else
            {
                if(s.charAt(i) != '(' && s.charAt(i) != ')')
                res +=  s.charAt(i);
            }
        }
        return res;
    }
}
