class Solution(object):
    def strStr(self, h, n):
        """
        :type haystack: str
        :type needle: str
        :rtype: int
        """
        for i in range(len(h)-len(n)+1):
            if h[i: i+len(n)] == n:
                return i
        return -1
        
