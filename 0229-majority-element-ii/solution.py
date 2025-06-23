class Solution(object):
    def majorityElement(self, nums):
        """
        :type nums: List[int]
        :rtype: List[int]
        """
        hash = {}
        l =[]
        for i in nums :
            if i in hash:
                hash[i] += 1
            else :
                hash[i] = 1
            if(hash[i]>len(nums)/3 ):
                l.append(i)
        if(len(l)!=1):
            l = list(set(l))
        return l
