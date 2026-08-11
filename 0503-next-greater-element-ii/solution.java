class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];
        Stack<Integer> st = new Stack<>();
        Arrays.fill(arr,-1);
        for(int i = 2*n-1 ; i >= 0 ; i--)
        {
            int in = i%n;
            while(!st.isEmpty() && nums[st.peek()] <= nums[in]){
                st.pop();
            }
            if(!st.isEmpty())
            {
                arr[in] = nums[st.peek()];
            }
            st.push(in);

        }
        return arr;
    }
}
