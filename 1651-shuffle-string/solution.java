class Solution {
    public String restoreString(String s, int[] in) {
  char[] result = new char[s.length()];
		for(int i = 0 ; i < s.length() ; i++)
		{
	
			result[in[i]] = s.charAt(i);
			
		}
        return new String(result);
    }
}
