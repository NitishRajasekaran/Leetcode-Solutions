class Solution(object):
    def bitwiseComplement(self, n):
        """
        :type n: int
        :rtype: int
        """
        b = bin(n)[2:]
        temp =''
        j = 0
        sum = 0
        for i in b:
          if i =='0':
            temp += '1'
          elif i == '1':
            temp += '0'
        temp = list(temp)
        for i in range(len(temp)):
          if temp[-(i+1)] == '1':
            sum += 1*pow(2,j) 
          j += 1
         
        return sum
          
        
