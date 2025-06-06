class Solution {
    public int lengthOfLastWord(String s) {
        
        String[] lword = s.split(" ");
        String word  = lword[lword.length - 1];
        int l = word.length();

        return l;
    }
}
