class Solution(object):
    def findTheArrayConcVal(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        ans =  0
        l , r  = 0 , len(nums)-1
        while l <= r :
            if l != r:
                k = str(nums[l])+str(nums[r])
            else:
                k = str(nums[l])
            ans += int(k) 
            print(k)
            l += 1
            r -= 1
        return ans

        
