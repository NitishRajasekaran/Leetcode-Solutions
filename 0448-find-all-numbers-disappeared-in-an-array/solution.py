class Solution(object):
    def findDisappearedNumbers(self, nums):
        """
        :type nums: List[int]
        :rtype: List[int]
        """
        se = set(nums)
        a = []
        i = 1
        for j in range(1,len(nums)+1):
            if j not in se:
                a.append(j)
            i += 1
        return a
                
        
