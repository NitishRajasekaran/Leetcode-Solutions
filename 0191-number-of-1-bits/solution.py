class Solution(object):
    def hammingWeight(self, n):
        """
        :type n: int
        :rtype: int
        """
        count = 0
        bi = bin(n)
        for i in bi:
            if i == '1' :  
                count += 1        
        return count
