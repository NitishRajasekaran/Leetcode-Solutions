import java.util.Stack;
class Solution {
    public boolean isValid(String s) {
        Stack<Character> c = new Stack<>();char b;
        for(int i = 0 ; i < s.length() ; i++)
        {
            char ch = s.charAt(i);
            if(ch == '(')
            {
                c.push(')');
            }
            else if(ch == '{')
            {
                c.push('}');
            }
            else if(ch == '[')
            {
                c.push(']');
            }
            else
            {
                if(c.isEmpty() || c.pop() != ch)
                {
                    return false;
                }
                
            }


        }
        return (c.isEmpty());
    }
}
