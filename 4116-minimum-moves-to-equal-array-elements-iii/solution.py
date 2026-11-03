class Solution(object):
    def minMoves(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        k = max(nums)
        res  = 0
        for i in nums :
            if k != i:
                res += k-i
        return res
        
