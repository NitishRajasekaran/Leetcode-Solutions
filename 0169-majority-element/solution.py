class Solution(object):
    def majorityElement(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        hash = {}
        for i in nums :
            if i in hash:
                hash[i] += 1
            else :
                hash[i] = 1
            if(hash[i]>len(nums)/2):
                return i
      

