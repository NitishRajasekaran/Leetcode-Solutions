class Solution(object):
    def findFinalValue(self, nums, original):
        """
        :type nums: List[int]
        :type original: int
        :rtype: int
        """
        if original not in nums :
            return original
        nums.sort()
        ref = original
        for i in nums:
            if i == ref : 
                ref = i * 2
            if ref not in nums :
                break
        return ref

        
