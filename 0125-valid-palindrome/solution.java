class Solution {
    public boolean isPalindrome(String s) {
        
        String pal = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String reverse = "";

        // Reverse the cleaned string
        for (int i = pal.length() - 1; i >= 0; i--) {
            reverse += pal.charAt(i);
        }

        // Compare original with reversed
        return pal.equals(reverse);
    }
}
