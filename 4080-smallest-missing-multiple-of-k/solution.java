class Solution {
    public int missingMultiple(int[] nums, int k) {
      Set<Integer> hs = new HashSet<>();
      for(int i : nums)
        hs.add(i);
        int cur = k;
        while(hs.contains(cur))
        {
            cur += k;
        }
        return cur;
    }
}
