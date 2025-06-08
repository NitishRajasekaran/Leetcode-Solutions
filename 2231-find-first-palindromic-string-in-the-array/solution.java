class Solution {
    public String firstPalindrome(String[] words) {
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            String reverse = "";
            
            for (int j = word.length() - 1; j >= 0; j--) {
                reverse += word.charAt(j);
            }
            
            if (word.equals(reverse)) {
                return word;
            }
        }
        return "";
    }
}

