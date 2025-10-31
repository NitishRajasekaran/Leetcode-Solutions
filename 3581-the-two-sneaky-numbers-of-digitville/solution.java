class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        HashMap<Integer ,Integer> hm = new HashMap<>();
        int j = 0;int[] res = new int[2];
	for(int i = 0 ; i<nums.length ; i++)
	{
		
		if(hm.containsKey(nums[i]))
		{
			
			hm.put(nums[i], hm.get(nums[i])+1);
		}
		else
		{
			
			hm.put(nums[i], 1);
		}
		
	}


	Set<Map.Entry<Integer,Integer>> h = hm.entrySet();
	
	for (Map.Entry<Integer, Integer> f : h) {
		
		if(f.getValue() == 2)
		{
			res[j] = f.getKey();
            j++;
		}
	
	
	
}
        return res;

    }
}
