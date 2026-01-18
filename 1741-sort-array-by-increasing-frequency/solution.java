class Solution {
    public int[] frequencySort(int[] nums) {
   int[] freq = new int[201];
   int[] res = new int[nums.length];
   int index = 0 , max = 0;
   for(int num : nums)
   {
    freq[num+100]++;
   }
   for(int i = 0 ; i <= 200 ; i++)
   {
    max = Math.max(max,freq[i]);
   }
   for(int f = 1 ; f <= max ; f++)
   {
    for(int val = 200 ; val >= 0 ; val--)
    {
        if(f == freq[val])
        {
            for(int i = 0 ; i < f ; i++)
            {
                res[index++] = val-100 ;
            }
        }
    }
   }

return res;
    }
}
