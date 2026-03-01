class Solution {
    public boolean checkIfPangram(String sentence) {
       List<Character> al = new ArrayList<>();
       al.add('a');
       for(int i = 1 ; i < 26 ; i++)
       {
        al.add((char)('a'+i));
       }
        for(int i = 0 ; i < sentence.length() ; i++){
           char c = sentence.charAt(i) ;
       

           al.remove((Character)c);
        }
       
       return al.isEmpty();
    }
}
