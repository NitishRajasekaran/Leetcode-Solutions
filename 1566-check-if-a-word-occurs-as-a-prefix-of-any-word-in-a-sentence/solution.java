class Solution {
    public int isPrefixOfWord(String sentence, String searchWord) {
        String[] s1 = sentence.split(" ");
        for(int i = 0 ; i< s1.length ; i++)
        {
            if(s1[i].equals(searchWord))
            {
                return i+1;
            }
            for(int j = 1 ; j < s1[i].length() ; j++)
            {
                if((s1[i].substring(0,j).equals(searchWord)))
                {
                    return i+1;
                }

            }
        }
        return -1;
    }
}
