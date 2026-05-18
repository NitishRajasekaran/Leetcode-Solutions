class Solution {
    public int[] nextGreaterElements(int[] nums) {
     int n = nums.length ;
     Stack<Integer> st = new Stack<>();
     int result[] = new int[n];
     Arrays.fill(result,-1);
     for(int i = 0 ; i < 2*n ; i++)
     {
        int ind = i % n;
        while(!st.isEmpty() && nums[ind] > nums[st.peek()]){
           int ti = st.pop();
           result[ti] = nums[ind];
        }
        if(i < n )
        st.push(ind);
     }   
     return result;
    }
}
