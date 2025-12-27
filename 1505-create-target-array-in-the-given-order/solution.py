class Solution(object):
    def createTargetArray(self, nums, index):
        """
        :type nums: List[int]
        :type index: List[int]
        :rtype: List[int]
        """
        arr = []
        ind = 0
        for i in nums :
            arr.insert(index[ind],i)
            ind += 1
        return arr

        
