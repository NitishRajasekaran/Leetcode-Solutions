class Solution {
    public boolean areNumbersAscending(String s) {
        String[] arr = s.split(" ");
        int prev = -1;
        for(String str : arr)
        {
            if(str.matches("\\d+"))
            {
                int n = Integer.parseInt(str);
                if(prev >= n)
                    return false;
                prev = n;
            }
        }
      
        return true;
    }
}
