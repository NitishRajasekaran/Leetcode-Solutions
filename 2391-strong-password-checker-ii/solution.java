class Solution {
    public boolean strongPasswordCheckerII(String pass) {
        boolean ch = false, l = false , u = false, one = false, sp = false ;
        for(int i = 0 ; i < pass.length() ; i++)
        {
            if( i != 0){
                if(pass.charAt(i) == pass.charAt(i-1))
                    return false;
            }
            if(pass.length() >= 8)
                ch = true;
            if(Character.isUpperCase(pass.charAt(i)))
                u = true;
            else if(Character.isLowerCase(pass.charAt(i)))
                l = true;
            else if(Character.isDigit(pass.charAt(i)))
                one = true;
            else
                sp = true;
        }
        return ch && u && l && one && sp;
    }
}
