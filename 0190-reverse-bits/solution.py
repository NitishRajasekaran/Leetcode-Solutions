class Solution(object):
    def reverseBits(self, n):
        """
        :type n: int
        :rtype: int
        """
        b = '{:032b}'.format(n)[::-1]
        return int(b,2)

        
