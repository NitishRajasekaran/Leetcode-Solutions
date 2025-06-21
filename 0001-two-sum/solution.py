class Solution(object):
    def twoSum(self, nums, target):
        """
        :type nums: List[int]
        :type target: int
        :rtype: List[int]
        """
        hash = {}
        for x,y in enumerate(nums):
            a = target - y
            if a in hash:
                return [hash[a],x]
            hash[y] = x

        
