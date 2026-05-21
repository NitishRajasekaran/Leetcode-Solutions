class Solution {
     
    public int findCenter(int[][] edges) {
        int[] n1 = edges[0];
        int[] n2 = edges[1];
        int ans = 0;
        
          if(n1[0] == n2[0] || n1[0] == n2[1])
          {
            return n1[0];
          }

       return n1[1];
    }

}
