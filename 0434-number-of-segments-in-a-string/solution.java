class Solution {
    public int countSegments(String s) {
    if(s.length()==0)
    {
        return 0;
    }
     String[] t = s.split(" ");
     int c = 0;
     for(String word :t)
     {
        if(!word.isEmpty())
        {
            c++;
        }
     }
     return c;
    }
}
