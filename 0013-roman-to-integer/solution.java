import java.util.Stack;
class Solution {
    public int romanToInt(String s) {
    Stack<Character> stack = new Stack<>();
    int value = 0;
    for(int i = 0 ; i< s.length() ; i++)
    {
        int t = 0 ;
        char c = s.charAt(i);
        if(c == 'I') t=1;
        else if(c == 'V') t = 5;
        else if(c == 'X') t= 10;
        else if(c =='L') t = 50;
        else if(c == 'C') t = 100;
        else if(c == 'D')t = 500;
        else if(c == 'M')t = 1000;

        if(!stack.isEmpty())
        {
            char top = stack.peek();
            int tval = 0;
            if (top == 'I' ) tval = 1;
            else if(top == 'X') tval = 10 ;
            else if(top == 'C') tval = 100;

            if((top == 'I' &&(c == 'V' || c == 'X')) || 
           ( top == 'X' &&(c == 'L' || c == 'C')) ||
            (top == 'C' &&(c == 'D' || c == 'M')) )
            {
                value += t - 2*tval;
            }
            else
            {
                value += t;
            }
        }
        else
        {
            value += t;
        }
        stack.push(c);
    }
    return value;
    }
}
