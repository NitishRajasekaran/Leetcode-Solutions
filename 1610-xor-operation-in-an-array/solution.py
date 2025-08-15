class Solution(object):
    def xorOperation(self, n, start):
        """
        :type n: int
        :type start: int
        :rtype: int
        """
        xsum = 0
        for i in range(n):
            temp = start +2*i
            xsum ^= temp
        return xsum

        
