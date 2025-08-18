class Solution(object):
    def isPerfectSquare(self, num):
        """
        :type num: int
        :rtype: bool
        """
        return ( math.floor(math.sqrt(num)) * math.floor(math.sqrt(num))) == num
       
        
        
