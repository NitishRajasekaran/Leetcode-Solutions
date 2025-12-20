class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        ArrayList<Integer> al = new ArrayList<>();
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
        Set<Map.Entry<Integer , Integer>> h = hm.entrySet();
        for(Map.Entry<Integer ,Integer> m : h)
        {
            if(m.getValue() > nums.length/3 )
            {
                al.add(m.getKey());
            }
        }
        return al;
    }
}
