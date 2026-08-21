class Solution {
    public int calPoints(String[] op) {
        Stack<Integer> st = new Stack<>();

        for(String c : op)
        {
            if(c.equals("+"))
            {
                int n = st.get(st.size()-1);
                int m = st.get(st.size()-2);
                st.push(n+m);
            }
            else if(c.equals("D"))
            
                st.push(st.peek()*2);
            else if(c.equals("C"))
                    st.pop();
            else
            {
                st.push(Integer.parseInt(c));
            }
        }
        int sum = 0 ;
        for(int i : st)
            sum += i;
        return sum;
    }
}
