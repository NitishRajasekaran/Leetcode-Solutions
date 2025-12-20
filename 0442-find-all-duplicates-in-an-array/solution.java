class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        ArrayList<Integer> al = new ArrayList<>();
        HashMap<Integer , Integer > hm = new HashMap<>();
        for(int i = 0 ; i<nums.length ; i++)
        {
            if(hm.containsKey(nums[i]))
            {
                hm.put(nums[i],hm.get(nums[i])+1);
            }
            else
            {
                hm.put(nums[i],1);
            }
        }
        Set<Map.Entry<Integer , Integer >> h = hm.entrySet();
        for(Map.Entry<Integer,Integer> m : h)
        {
            if(m.getValue() > 1)
            {
                al.add(m.getKey());
            }
        }
        return al;
    }
}
