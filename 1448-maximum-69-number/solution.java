class Solution {
    public int maximum69Number (int num) {
        char[] C = String.valueOf(num).toCharArray();
        for(int i = 0 ; i< C.length ; i++ )
        {
            if(C[i] == '6')
            {
                C[i] = '9';
                break;
            }
        }
        return Integer.parseInt(new String(C));
    }
}
