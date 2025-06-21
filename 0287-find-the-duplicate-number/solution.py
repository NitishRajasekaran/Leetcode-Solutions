class Solution(object):
    def findDuplicate(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        hash = {}
        for i in nums:
            if i in hash:
                hash[i] +=1
            else: 
                hash[i] = 1
        ma = max(hash, key=hash.get)
        return ma

        

        
