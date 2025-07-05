class Solution(object):
    def findLucky(self, arr):
        """
        :type arr: List[int]
        :rtype: int
        """
        hash = {}
        
        for i in arr:
            if i in hash:
                hash[i]+=1
            else:
                hash[i] =1
        for i in reversed(list(hash)):
            if i == hash[i]:
                return i
        return -1
             
                


        
