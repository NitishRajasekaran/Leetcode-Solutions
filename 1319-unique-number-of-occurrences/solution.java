class Solution {
    public boolean uniqueOccurrences(int[] arr) {
       
	        HashMap<Integer , Integer > hm = new HashMap<>();
	        for (int i : arr)
	        {
	            if (hm.containsKey(i))
	            {
	                hm.put( i , hm.get(i)+1);

	            }
	            else{
	                hm.put(i,1);
	            }
	        }
	            ArrayList<Integer> al = new ArrayList<>();
	            for (int i : hm.values())
	            {
	              al.add(i);
	            }
	            HashSet<Integer> hs = new HashSet<>(al);
	            if (hs.size() == al.size())
	            {
	                return true;

	            }
                return false;
	            
    }
}
