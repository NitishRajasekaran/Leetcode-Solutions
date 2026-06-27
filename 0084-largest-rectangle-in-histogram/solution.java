class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int n = heights.length;
        int area = Integer.MIN_VALUE;
        for(int i = 0 ; i <n ;i++ )
        {
            while(!st.isEmpty() && heights[st.peek()] > heights[i]) 
            {
                int ele = heights[st.pop()];
                int nse = i;
                int pse = st.isEmpty() ? -1 : st.peek();
                area = Math.max(ele*(nse-pse-1),area);
            }
            st.push(i);
        }
        while(!st.isEmpty())
        {
            int ele = heights[st.pop()];
            int nse = n;
            int pse = st.isEmpty() ? -1 : st.peek();
            area = Math.max(area , ele*(nse-pse-1));
        }
        return area;
    }
}
