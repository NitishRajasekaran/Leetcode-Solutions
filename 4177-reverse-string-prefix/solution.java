class Solution {
    public String reversePrefix(String s, int k) {
        char[] ch = s.toCharArray();
        k--;
        int i = 0;
        while(i <= k)
        {
            char temp = ch[i];
            ch[i] = ch[k];
            ch[k] = temp;
            i++;
            k--;
        }
        return new String(ch);
    }
}
