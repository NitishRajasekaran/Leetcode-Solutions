class Solution(object):
    def convertToBase7(self, num):
        """
        :type num: int
        :rtype: str
        """
     
        if num == 0:
            return "0"
    
        negative = num < 0
        num = abs(num)
        b7 = ''
    
        while num != 0:
            temp = num % 7
            b7 += str(temp)
            num //= 7
    
        if negative:
            return '-' + b7[::-1]
        return b7[::-1]




        
