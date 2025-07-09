class Solution(object):
    def reverseWords(self, s):
        """
        :type s: str
        :rtype: str
        """
        out = s.split()
        return ' '.join(out[::-1]) 
        
