class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int n = nums1.length ; int m = nums2.length;
    ArrayList<Integer> al = new ArrayList<>();

      int i = 0 , j = 0;
        while(i < n && j < m)
        {
            if(nums1[i] < nums2[j])
            {
                i++;
            }
            else if(nums1[i] > nums2[j])
            {
                j++;
            }
            else
            {
                al.add(nums1[i]);
                i++;
                j++;
            }
        }
        int[] ans = new int[al.size()];
        for(int k = 0 ; k < al.size();k++)
        {
            ans[k] = al.get(k);

        }
        return ans;
    }
}
