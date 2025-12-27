class Solution(object):
    def clearDigits(self, s):
        """
        :type s: str
        :rtype: str
        """
        s  = list(s)
        stack = []
        for i in range(len(s)):
            if(s[i].isalpha()):
                stack.append(s[i])
            else :
                    stack.pop()
            i += 1
        return "".join(stack) 
        
