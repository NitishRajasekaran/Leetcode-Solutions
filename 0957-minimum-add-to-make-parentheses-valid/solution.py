class Solution(object):
    def minAddToMakeValid(self, s):
        """
        :type s: str
        :rtype: int
        """
        op , add = 0 , 0
        for i in s:
            if i == '(':
                op += 1
            else:
                if op > 0:
                    op -= 1
                else:
                    add += 1
        return op+add

        
