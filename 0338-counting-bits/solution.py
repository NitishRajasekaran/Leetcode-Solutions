class Solution(object):
    def countBits(self, n):
        """
        :type n: int
        :rtype: List[int]
        """
        
        l = []
        for i in range(n+1):
            bif = bin(i)[2:]
            c = bif.count('1')
            l.append(c)
        return l


        
