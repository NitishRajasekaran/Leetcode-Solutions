class Solution {
    public boolean validMountainArray(int[] arr) {
       int i  = 1 ;boolean f = false;
       if(arr.length < 3) return false;
       while( i < arr.length && arr[i] > arr[i-1])
       {
        i++;f = true;
       }
       if(   i == arr.length) return false;
       while(i < arr.length && arr[i] < arr[i-1])
       {
        i++;
       }
       return f && i == arr.length;
    }
}
