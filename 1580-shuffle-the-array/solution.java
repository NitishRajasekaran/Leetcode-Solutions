class Solution {
    public int[] shuffle(int[] nums, int n) {
       int[] arr = new int[nums.length];
       int i = 0 ; 
       int j = nums.length /2;int mid = j ;
       int index = 0;
       while(index < nums.length)
       {
        if(index %2 == 0)
        {
            arr[index] = nums[i]; 
            i++;


        } 
        else
        {
            arr[index] = nums[j];
            j++;
            
        }
        index++;
       }
       return arr;
    }
}
