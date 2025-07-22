class Solution {
    public String defangIPaddr(String address) {
        String rev = "";
        for(int i = 0 ; i <address.length(); i++)
        {
            char c = address.charAt(i);
            if(c == '.')
            {
                rev += "[.]";
            }
            else
            {
                rev += c;
            }
        }
        return rev;
    }
}
