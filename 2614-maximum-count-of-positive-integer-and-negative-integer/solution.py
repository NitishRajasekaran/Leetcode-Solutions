class Solution(object):
    def maximumCount(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        cp,cn = 0,0
        for i in range(len(nums)):
            if (nums[i] < 0):
                cn += 1
            elif (nums[i] > 0):
                cp += 1
        return cn if cn > cp else cp
        
