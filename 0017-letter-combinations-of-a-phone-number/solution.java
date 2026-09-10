class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if(digits.isEmpty())
            return res;
        String[] map = {"abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        back("",map,digits,res);
        return res;
    }
    public void back(String comb , String[] map , String next , List<String> out )
    {
        if(next.isEmpty())
        {
            out.add(comb);
            return;
        }
        else
        {
            String letters = map[next.charAt(0)-'2'];  
            for(char l : letters.toCharArray())
            {
                back(comb+l , map , next.substring(1),out);
            }
        }
    }
}
