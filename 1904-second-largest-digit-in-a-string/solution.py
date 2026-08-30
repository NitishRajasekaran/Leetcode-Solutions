class Solution(object):
    def secondHighest(self, s):
        """
        :type s: str
        :rtype: int
        """
   


        nums = "1234567890"
        dig = []

        for i in range(len(s)):
            if s[i] in nums :
                dig.append(int(s[i]))
        dig =  set(dig)
        if(len(dig) > 0):
            dig.remove(max(dig))
            if(len(dig) > 0 ) :
                return max(dig)
        return -1  




        
