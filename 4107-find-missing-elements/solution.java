class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        Arrays.sort(nums);
        List<Integer> l = new ArrayList<>();
        int ele = nums[0];
        for(int i = 0; i < nums.length ; ele++,i++)
          
          {  if(nums[i] > ele)
            {
                l.add(ele);
                i--;
            }
            }
        return l;
    }
}
