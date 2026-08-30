class Solution(object):
    def findKthPositive(self, arr, k):
        """
        :type arr: List[int]
        :type k: int
        :rtype: int
        """
        arr= set(arr)
        for i in range(1,len(arr)+k+1):
            if i not in arr :
                k -= 1
            if k == 0:
                return i
        
