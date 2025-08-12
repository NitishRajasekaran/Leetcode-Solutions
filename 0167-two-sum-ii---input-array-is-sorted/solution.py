class Solution(object):
    def twoSum(self, nums, target):
        """
        :type numbers: List[int]
        :type target: int
        :rtype: List[int]
        """
        hash = {}
        for x,y in enumerate(nums):
            a = target - y
            if a in hash:
                return(hash[a],x+1)
            hash[y]=x+1


        
        
