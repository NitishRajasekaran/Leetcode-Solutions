class Solution {
    public int[] dailyTemperatures(int[] t) {
        Stack<Integer> st = new Stack<>();
        int n = t.length;
        int res[] = new int[n];
     
        for(int i =0 ; i < n ; i++){
            while(!st.isEmpty() && t[st.peek()] < t[i])
                res[st.peek()] = i-st.pop();
         
            st.push(i);
        }
        return res;
    }
}
