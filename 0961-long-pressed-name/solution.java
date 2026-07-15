class Solution {
    public boolean isLongPressedName(String n, String t) {
       int i = 0 , j = 0 ;
       while( j < t.length()){
        if(i < n.length() && n.charAt(i) == t.charAt(j)){
            i++;j++;
        }
        else if(i > 0 && n.charAt(i-1) == t.charAt(j)){j++;}
        else return false;

       }
       return i == n.length();
    }
}
